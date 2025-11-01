package kotlin.coroutines.jvm.internal;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX WARN: Method from annotation default annotation not found: i */
/* JADX WARN: Method from annotation default annotation not found: n */
/* JADX WARN: Method from annotation default annotation not found: s */
@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
/* loaded from: classes.dex */
public @interface DebugMetadata {
    /* renamed from: c */
    String m488c() default "";

    /* renamed from: f */
    String m489f() default "";

    /* renamed from: l */
    int[] m490l() default {};

    /* renamed from: m */
    String m491m() default "";

    /* renamed from: v */
    int m492v() default 1;
}
