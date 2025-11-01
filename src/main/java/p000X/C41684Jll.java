package p000X;

import com.facebook.base.activity.DeliverOnNewIntentWhenFinishing;
import com.google.common.base.Optional;
import com.google.common.collect.HashBasedTable;
import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.util.LinkedHashMap;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.Jll, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41684Jll {
    public static final C41684Jll A04 = new C41684Jll();
    public int A00;
    public int A01;
    public final AbstractC41802Jnr A02;
    public final Map A03;

    public C41684Jll() {
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        HashBasedTable.Factory factory = new HashBasedTable.Factory();
        factory.expectedSize = 0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        HashBasedTable hashBasedTable = new HashBasedTable();
        hashBasedTable.backingMap = linkedHashMapA10;
        hashBasedTable.factory = factory;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A02 = hashBasedTable;
        this.A03 = AnonymousClass001.A0w();
    }

    public synchronized boolean A00(AnnotatedElement annotatedElement) {
        Annotation annotation;
        try {
            AbstractC41802Jnr abstractC41802Jnr = this.A02;
            Optional optional = (Optional) abstractC41802Jnr.A02(annotatedElement, DeliverOnNewIntentWhenFinishing.class);
            if (optional != null) {
                this.A00++;
                annotation = (Annotation) optional.orNull();
            } else {
                annotation = annotatedElement.getAnnotation(DeliverOnNewIntentWhenFinishing.class);
                abstractC41802Jnr.A03(annotatedElement, DeliverOnNewIntentWhenFinishing.class, Optional.fromNullable(annotation));
                this.A01++;
            }
        } finally {
        }
        return AnonymousClass001.A1S(annotation);
    }
}
