package p000X;

import java.util.Iterator;

/* renamed from: X.RQn, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC54862RQn implements Runnable {
    public static final String __redex_internal_original_name = "IgluDynamicMediaGraph$processRendererEvent$2";
    public final /* synthetic */ P31 A00;
    public final /* synthetic */ InterfaceC55820RqG A01;

    public RunnableC54862RQn(P31 p31, InterfaceC55820RqG interfaceC55820RqG) {
        this.A00 = p31;
        this.A01 = interfaceC55820RqG;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Iterator itA0z = C18N.A0z(this.A00.A05.A02);
        while (itA0z.hasNext()) {
            C24750yX.A0C(itA0z.next());
        }
    }
}
