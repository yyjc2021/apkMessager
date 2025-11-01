package p000X;

import android.content.Context;
import com.facebook.video.engine.api.VideoPlayerParams;
import java.lang.ref.WeakReference;

/* renamed from: X.88i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1734988i {
    public C200529er A00;
    public VideoPlayerParams A01;
    public C9VG A02;
    public WeakReference A03;
    public final C1Ae A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C1735088j A07;
    public final Context A08;

    public C1734988i(C1Ae c1Ae) {
        this.A04 = c1Ae;
        Context context = (Context) AbstractC272018e.A09(c1Ae.A00.A00, 66026);
        this.A08 = context;
        this.A06 = C27791Ba.A00(context, 148471);
        this.A05 = C273518x.A00(66520);
        this.A03 = new WeakReference(null);
        this.A07 = new C1735088j(this);
    }

    public static final void A00(C1734988i c1734988i) {
        c1734988i.A03.clear();
        c1734988i.A01 = null;
        C200529er c200529er = c1734988i.A00;
        if (c200529er != null) {
            c200529er.A02 = null;
            c200529er.A04 = null;
            QOH qoh = (QOH) c200529er.A03.get();
            if (qoh != null) {
                C273418w.A0E(((P5A) qoh).A03).execute(new AT1(qoh, c200529er));
            }
            c1734988i.A00 = null;
        }
        c1734988i.A02 = null;
    }
}
