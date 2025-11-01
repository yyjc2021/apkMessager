package p000X;

import android.view.ViewGroup;
import android.view.animation.ScaleAnimation;
import android.widget.ImageView;
import com.facebook.messaging.composer.mediaclips.avataraudiomessages.msys.data.AvatarAudioMessagePose;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.Ctw */
/* loaded from: classes6.dex */
public final class C27380Ctw {
    public int A00;
    public ViewGroup A01;
    public ScaleAnimation A02;
    public ScaleAnimation A03;
    public C2DT A04;
    public CR7 A05;
    public C181788h1 A06;
    public AvatarAudioMessagePose A07;
    public Object A08;
    public Map A09;
    public AtomicBoolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;

    public static final void A00(C27380Ctw c27380Ctw, E93 e93, boolean z) {
        ImageView imageView;
        c27380Ctw.A0A.set(z);
        CLE cle = CLE.A02;
        AvatarAudioMessagePose avatarAudioMessagePose = c27380Ctw.A07;
        C03R c03rA17 = C18N.A17(cle, avatarAudioMessagePose.A04);
        C03R c03rA172 = C18N.A17(CLE.A05, avatarAudioMessagePose.A03);
        CLE cle2 = CLE.A03;
        Map mapA0D = C05A.A0D(c03rA17, c03rA172, C18N.A17(cle2, avatarAudioMessagePose.A06), C18N.A17(CLE.A06, avatarAudioMessagePose.A02), C18N.A17(CLE.A04, avatarAudioMessagePose.A05));
        c27380Ctw.A01.setContentDescription(c27380Ctw.A07.A01);
        AtomicInteger atomicInteger = new AtomicInteger(mapA0D.size());
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        Iterator itA12 = AnonymousClass001.A12(mapA0D);
        while (itA12.hasNext()) {
            Map.Entry entry = (Map.Entry) itA12.next();
            if (entry.getValue() != null && (!z || entry.getKey() == cle2 || (entry.getKey() == cle && C18N.A1X(C1CO.A0B(C1BN.A02(), 0), 2342164654282983159L) && c27380Ctw.A07.A00 != 4))) {
                if (e93 != null) {
                    AnonymousClass001.A09().postDelayed(new RunnableC28714Dfb(e93, atomicBoolean), 3000L);
                }
                synchronized (c27380Ctw.A08) {
                    CSM csm = (CSM) c27380Ctw.A09.get(entry.getKey());
                    imageView = csm != null ? csm.A00 : null;
                }
                if (imageView != null) {
                    InterfaceC162197iL interfaceC162197iLA02 = C5LL.A02(AnonymousClass001.A0i(entry), null);
                    C53G c53gA0E = AbstractC165607oQ.A0E();
                    c53gA0E.A0J = true;
                    AbstractC1286864n.A04(imageView, new B6X(c27380Ctw, e93, entry, atomicBoolean, atomicInteger), AbstractC22352AkD.A0G(c53gA0E), interfaceC162197iLA02, AbstractC26638Ch7.A00);
                }
            } else if (C18N.A1X(C1CO.A0B(C1BN.A02(), 0), 36321645069354744L)) {
                c27380Ctw.A04.A0C(C2CD.A01(AnonymousClass001.A0i(entry)), AbstractC26638Ch7.A00);
            }
        }
    }
}
