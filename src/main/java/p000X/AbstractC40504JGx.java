package p000X;

import java.lang.reflect.InvocationTargetException;

/* renamed from: X.JGx */
/* loaded from: classes8.dex */
public abstract class AbstractC40504JGx {
    public static final C42452K8c A00() throws Exception {
        try {
            Object objA0n = AbstractC93754aD.A0n(C41041JbC.class);
            C24750yX.A0K(objA0n, "null cannot be cast to non-null type com.meta.metaai.imagine.graphql.model.GenAIImagineGenerateMutation.BuilderForParams");
            return (C42452K8c) objA0n;
        } catch (Exception e) {
            if ((e instanceof ClassNotFoundException) || (e instanceof IllegalAccessException) || (e instanceof InstantiationException) || (e instanceof InvocationTargetException) || (e instanceof NoSuchMethodException)) {
                throw AnonymousClass001.A0U(e);
            }
            throw e;
        }
    }
}
