package p000X;

import java.lang.reflect.InvocationTargetException;

/* renamed from: X.JHf, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC40512JHf {
    public static final K8A A00() {
        try {
            Object objA0n = AbstractC93754aD.A0n(C41070Jbf.class);
            C24750yX.A0K(objA0n, "null cannot be cast to non-null type com.meta.metaai.task.graphql.model.MetaAITaskSingleQuery.BuilderForTaskId");
            return (K8A) objA0n;
        } catch (Exception e) {
            if ((e instanceof ClassNotFoundException) || (e instanceof IllegalAccessException) || (e instanceof InstantiationException) || (e instanceof InvocationTargetException) || (e instanceof NoSuchMethodException)) {
                throw AnonymousClass001.A0U(e);
            }
            throw e;
        }
    }
}
