# Doker의 PostgreSql을 DB연결 작업을 로컬헤서 할때
    1. host.docker.internal -- host url
    2. pg_hba.conf --> host    all             all             0.0.0.0/0               md5 (추가)
    3. port : 5431:5432
    EX) docker run -d -p 80:80 nginx        --> 호스트의 80번 포트를 컨테이너의 80번 포트와 연결
    EX) docker run -d -p 8080:80 httpd      --> 호스트의 8080번 포트를 컨테이너의 80번 포트와 연결
    EX) docker run -d -p 127.0.0.1:80:80    --> 특정 호스트 IP의 80번 포트를 컨테이너의 80번 포트와 연결
    

