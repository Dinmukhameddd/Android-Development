package com.example.offlinecache.data;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u000bB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\b\u001a\u00020\tH\u0086@\u00a2\u0006\u0002\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f"}, d2 = {"Lcom/example/offlinecache/data/PostRepository;", "", "api", "Lcom/example/offlinecache/data/remote/ApiService;", "dao", "Lcom/example/offlinecache/data/local/PostDao;", "<init>", "(Lcom/example/offlinecache/data/remote/ApiService;Lcom/example/offlinecache/data/local/PostDao;)V", "loadPosts", "Lcom/example/offlinecache/data/PostRepository$LoadResult;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LoadResult", "app_debug"})
public final class PostRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.example.offlinecache.data.remote.ApiService api = null;
    @org.jetbrains.annotations.NotNull()
    private final com.example.offlinecache.data.local.PostDao dao = null;
    
    public PostRepository(@org.jetbrains.annotations.NotNull()
    com.example.offlinecache.data.remote.ApiService api, @org.jetbrains.annotations.NotNull()
    com.example.offlinecache.data.local.PostDao dao) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object loadPosts(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.offlinecache.data.PostRepository.LoadResult> $completion) {
        return null;
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\t\u0010\u000e\u001a\u00020\u0006H\u00c6\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u00c6\u0001J\u0013\u0010\u0010\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0016"}, d2 = {"Lcom/example/offlinecache/data/PostRepository$LoadResult;", "", "posts", "", "Lcom/example/offlinecache/data/local/PostEntity;", "fromCache", "", "<init>", "(Ljava/util/List;Z)V", "getPosts", "()Ljava/util/List;", "getFromCache", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "app_debug"})
    public static final class LoadResult {
        @org.jetbrains.annotations.NotNull()
        private final java.util.List<com.example.offlinecache.data.local.PostEntity> posts = null;
        private final boolean fromCache = false;
        
        public LoadResult(@org.jetbrains.annotations.NotNull()
        java.util.List<com.example.offlinecache.data.local.PostEntity> posts, boolean fromCache) {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.List<com.example.offlinecache.data.local.PostEntity> getPosts() {
            return null;
        }
        
        public final boolean getFromCache() {
            return false;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.List<com.example.offlinecache.data.local.PostEntity> component1() {
            return null;
        }
        
        public final boolean component2() {
            return false;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.example.offlinecache.data.PostRepository.LoadResult copy(@org.jetbrains.annotations.NotNull()
        java.util.List<com.example.offlinecache.data.local.PostEntity> posts, boolean fromCache) {
            return null;
        }
        
        @java.lang.Override()
        public boolean equals(@org.jetbrains.annotations.Nullable()
        java.lang.Object other) {
            return false;
        }
        
        @java.lang.Override()
        public int hashCode() {
            return 0;
        }
        
        @java.lang.Override()
        @org.jetbrains.annotations.NotNull()
        public java.lang.String toString() {
            return null;
        }
    }
}