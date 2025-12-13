<div id="etroca-readme">
    <h1><span style="font-size: 1.2em;">⚡</span> eTroca API: Backend de Trocas Colaborativas</h1>

    <p align="center">
        <img src="https://img.shields.io/badge/Spring_Boot-6CC24A?style=for-the-badge&logo=spring&logoColor=white" alt="Spring Boot Badge"/>
        <img src="https://img.shields.io/badge/Java-007396?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java Badge"/>
        <img src="https://img.shields.io/badge/JWT-000000?style=for-the-badge&logo=json-web-tokens&logoColor=white" alt="JWT Badge"/>
    </p>

    <hr>

    <h2>🎯 Sobre o Projeto</h2>

    <p>O <strong>eTroca</strong> é uma API RESTful robusta, desenvolvida para ser o <em>core</em> de um aplicativo de trocas e colaboração. Utilizando <strong>Spring Boot</strong> e <strong>Spring Security</strong>, focamos em oferecer uma experiência segura e escalável para a gestão de usuários e itens de troca (Posts). A autenticação é totalmente baseada em <strong>JSON Web Tokens (JWT)</strong>.</p>

    <h3>✨ Principais Funcionalidades</h3>
    <ul>
        <li><strong>🔒 Autenticação e Autorização:</strong> Sistema de Login e Registro seguro, com criptografia de senha (Bcrypt) e gerenciamento de sessão <code>STATELESS</code> via JWT.</li>
        <li><strong>👤 Gestão de Perfil:</strong> Consulta e registro de detalhes do usuário.</li>
        <li><strong>📝 Posts de Troca:</strong> CRUD (Create, Read, Delete) completo para os posts, incluindo listagem para Feed e posts próprios.</li>
        <li><strong>🖼️ Upload de Mídia:</strong> Armazenamento local de imagens para os posts em um diretório <code>/uploads/</code>.</li>
        <li><strong>🤝 Expressão de Interesse:</strong> Funcionalidade de marcação e desmarcação de interesse nos posts de outros usuários.</li>
        <li><strong>🌐 Configuração Web:</strong> Tratamento de CORS para comunicação com o frontend (<code>http://localhost:3000</code>) e disponibilização dos arquivos de upload.</li>
    </ul>

    <hr>

    <h2>🛠️ Stack Tecnológica</h2>

    <p>O projeto foi construído utilizando as seguintes tecnologias:</p>
    <ul>
        <li><strong>Backend:</strong> Java, Spring Boot 3.x, Spring Security, Spring Data JPA.</li>
        <li><strong>Segurança:</strong> JWT, Bcrypt.</li>
        <li><strong>Ferramentas:</strong> Lombok, Maven.</li>
    </ul>

    <hr>

    <h2>⚙️ Configuração e Execução</h2>

    <h3>Pré-requisitos</h3>
    <ul>
        <li>Java Development Kit (JDK) 17+</li>
        <li>Maven</li>
        <li>Banco de Dados (e.g., PostgreSQL, MySQL)</li>
    </ul>

    <h3>1. Clonando o Repositório</h3>
    <pre><code>git clone [URL_DO_SEU_REPOSITÓRIO]
cd [nome-do-projeto]</code></pre>

    <h3>2. Ajustes de Configuração</h3>
    <ol>
        <li><strong>Chave JWT:</strong> Recomenda-se mover a chave secreta do <code>JwtService.java</code> para uma variável de ambiente para maior segurança.</li>
        <li><strong>Banco de Dados:</strong> Configure as propriedades de conexão no arquivo <code>application.properties</code> ou <code>application.yml</code> (conexão, driver, dialeto JPA, etc.).</li>
        <li><strong>Diretório de Upload:</strong> A API irá criar e usar a pasta <code>uploads/</code> no diretório raiz para armazenar as imagens. Verifique as permissões de escrita.</li>
    </ol>

    <h3>3. Subindo a Aplicação</h3>
    <pre><code># Executar via Maven
./mvnw spring-boot:run</code></pre>
    <p>A API estará acessível em <code>http://localhost:8080</code>.</p>

    <hr>

    <h2>🗺️ Endpoints da API</h2>

    <p>Todos os endpoints são prefixados por <code>/api</code>.</p>

    <h3>🔐 Autenticação (<code>/api/auth</code>)</h3>
    <table>
        <thead>
            <tr>
                <th>Método</th>
                <th>Endpoint</th>
                <th>Descrição</th>
                <th>Requer Autenticação</th>
            </tr>
        </thead>
        <tbody>
            <tr>
                <td><code>POST</code></td>
                <td><code>/register</code></td>
                <td>Registra um novo usuário.</td>
                <td>Não</td>
            </tr>
            <tr>
                <td><code>POST</code></td>
                <td><code>/login</code></td>
                <td>Autentica, retorna um <code>jwtToken</code> via Cookie HTTP-Only e no corpo da resposta.</td>
                <td>Não</td>
            </tr>
            <tr>
                <td><code>GET</code></td>
                <td><code>/me</code></td>
                <td>Retorna o perfil do usuário logado (<code>UserDTO</code>).</td>
                <td>Sim</td>
            </tr>
        </tbody>
    </table>

    <h3>📰 Posts (<code>/api/posts</code>)</h3>
    <table>
        <thead>
            <tr>
                <th>Método</th>
                <th>Endpoint</th>
                <th>Descrição</th>
                <th>Requer Autenticação</th>
            </tr>
        </thead>
        <tbody>
            <tr>
                <td><code>GET</code></td>
                <td><code>/feed</code></td>
                <td>Retorna a lista de posts para o feed.</td>
                <td>Sim</td>
            </tr>
            <tr>
                <td><code>GET</code></td>
                <td><code>/my-posts</code></td>
                <td>Retorna os posts criados pelo usuário autenticado.</td>
                <td>Sim</td>
            </tr>
            <tr>
                <td><code>POST</code></td>
                <td><code>/create</code></td>
                <td>Cria um novo post (espera <code>multipart/form-data</code>).</td>
                <td>Sim</td>
            </tr>
            <tr>
                <td><code>DELETE</code></td>
                <td><code>/{postId}</code></td>
                <td>Deleta um post pelo ID (somente o criador).</td>
                <td>Sim</td>
            </tr>
            <tr>
                <td><code>POST</code></td>
                <td><code>/{postId}/interest</code></td>
                <td>Alterna o status de interesse do usuário no post.</td>
                <td>Sim</td>
            </tr>
        </tbody>
    </table>

    <hr>

    <h2>🛡️ Detalhes de Segurança (JWT)</h2>

    <p>O fluxo de segurança utiliza um <code>OncePerRequestFilter</code> (<code>JwtAuthenticationFilter.java</code>) para inspecionar o token em todas as requisições, exceto nas rotas de registro e login.</p>

    <p>O <code>JwtService.java</code> é responsável por:</p>
    <ul>
        <li>Gerar o token com o <code>email</code> (subject) e <code>userId</code> (claim).</li>
        <li>Validar a assinatura e o tempo de expiração (24h).</li>
        <li>Extrair o <code>email</code> para carregar o <code>UserDetails</code>.</li>
    </ul>
    
    <p>Para visualizar melhor esse fluxo, imagine:</p>
    

</div>
