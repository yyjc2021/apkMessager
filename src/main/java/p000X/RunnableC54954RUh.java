package p000X;

import com.facebook.videolite.transcoder.base.composition.MediaEffect;
import java.util.Iterator;

/* renamed from: X.RUh, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC54954RUh implements Runnable {
    public static final String __redex_internal_original_name = "IgluDynamicMediaGraph$removeEffect$1";
    public final /* synthetic */ P31 A00;
    public final /* synthetic */ MediaEffect A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;

    public RunnableC54954RUh(P31 p31, MediaEffect mediaEffect, String str, String str2) {
        this.A00 = p31;
        this.A01 = mediaEffect;
        this.A02 = str;
        this.A03 = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        QPm qPm = this.A00.A05;
        MediaEffect mediaEffect = this.A01;
        String str = this.A02;
        String str2 = this.A03;
        Iterator itA0z = C18N.A0z(qPm.A02);
        while (itA0z.hasNext()) {
            InterfaceC55909RsB interfaceC55909RsB = (InterfaceC55909RsB) C18N.A0o(itA0z);
            if (interfaceC55909RsB.isEffectSupported(mediaEffect)) {
                interfaceC55909RsB.CoV(qPm.A01, mediaEffect, str, str2);
                return;
            }
        }
        qPm.A00.A00(PhV.A0Q);
    }
}
