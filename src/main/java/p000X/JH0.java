package p000X;

import java.lang.reflect.InvocationTargetException;

/* loaded from: classes8.dex */
public abstract class JH0 {
    public static final C42457K8h A00() throws Exception {
        try {
            Object objA0n = AbstractC93754aD.A0n(C41049JbK.class);
            C24750yX.A0K(objA0n, "null cannot be cast to non-null type com.meta.metaai.imagine.graphql.model.GenAIImagineSuggestionsQueryMutation.BuilderForSurface");
            return (C42457K8h) objA0n;
        } catch (Exception e) {
            if ((e instanceof ClassNotFoundException) || (e instanceof IllegalAccessException) || (e instanceof InstantiationException) || (e instanceof InvocationTargetException) || (e instanceof NoSuchMethodException)) {
                throw AnonymousClass001.A0U(e);
            }
            throw e;
        }
    }
}
