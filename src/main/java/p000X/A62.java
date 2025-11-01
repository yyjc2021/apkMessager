package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.p116ui.media.attachments.source.MediaResourceSendSource;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class A62 {
    public C207869ti A00;
    public C199429ba A01;
    public ThreadKey A02;
    public ThreadKey A03;
    public MediaResource A04;
    public Integer A05;
    public Integer A07;
    public A4b A08;
    public final C273418w A09 = C273318u.A00(69252);
    public final C273418w A0A = C273518x.A00(148438);
    public final C273418w A0B = C273518x.A00(66715);
    public Integer A06 = C0RG.A01;

    public static final long A00(A62 a62) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        MediaResource mediaResource = a62.A04;
        if (mediaResource != null) {
            return timeUnit.toSeconds(mediaResource.A08);
        }
        throw AnonymousClass001.A0O();
    }

    public static final void A01(A62 a62) {
        MediaResource mediaResource = a62.A04;
        if (mediaResource != null) {
            A02(a62, mediaResource);
            return;
        }
        Integer num = a62.A06;
        Integer num2 = C0RG.A0C;
        A4b a4b = a62.A08;
        if (num == num2) {
            if (a4b != null) {
                A4b.A02(a4b);
                return;
            }
        } else if (a4b != null) {
            AbstractC93754aD.A0I(a4b.A07).postDelayed(a4b.A0A, 500L);
            return;
        }
        C24750yX.A0O("audioComposerRecorder");
        throw C0RU.createAndThrow();
    }

    public static final void A02(A62 a62, MediaResource mediaResource) {
        boolean z;
        int iIntValue = a62.A06.intValue();
        if (iIntValue == 0) {
            if (a62.A03 != null) {
                C273418w.A0G(a62.A0B);
                if (C183888l0.A00(mediaResource)) {
                    if (a62.A05 != null) {
                        C5VS c5vs = new C5VS();
                        c5vs.A08(mediaResource);
                        c5vs.A0e = a62.A05;
                        mediaResource = AbstractC93734aB.A0p(c5vs);
                        z = true;
                    } else {
                        z = false;
                    }
                    C199429ba c199429ba = a62.A01;
                    if (c199429ba != null) {
                        ThreadKey threadKey = a62.A03;
                        if (threadKey == null) {
                            throw AnonymousClass001.A0O();
                        }
                        MediaResource mediaResource2 = mediaResource;
                        Iterator it = c199429ba.A00.iterator();
                        MediaResource mediaResource3 = null;
                        while (it.hasNext()) {
                            MediaResource mediaResourceBpg = ((InterfaceC22247AiR) it.next()).Bpg(threadKey, mediaResource);
                            if (mediaResourceBpg != null) {
                                mediaResource3 = mediaResourceBpg;
                            }
                        }
                        if (mediaResource3 != null) {
                            mediaResource2 = mediaResource3;
                        }
                        long j = mediaResource.A08;
                        MediaResourceSendSource mediaResourceSendSource = mediaResource2.A0Z;
                        String str = (mediaResourceSendSource == null || mediaResourceSendSource.A00 != C5VY.A0l) ? null : "preview";
                        C133736Py c133736Py = (C133736Py) C273418w.A0D(a62.A09);
                        long seconds = TimeUnit.MILLISECONDS.toSeconds(j);
                        Integer num = a62.A07;
                        c133736Py.A04(seconds, str, z, num != null ? AbstractC202399it.A00(num) : null);
                    }
                } else {
                    ((C133736Py) C273418w.A0D(a62.A09)).Bgn(AnonymousClass001.A0L(AbstractC93724aA.A00(232)));
                }
            }
            a62.A04 = null;
            return;
        }
        a62.A04 = mediaResource;
        if (iIntValue == 1) {
            return;
        }
        C199429ba c199429ba2 = a62.A01;
        if (c199429ba2 != null) {
            Iterator it2 = c199429ba2.A00.iterator();
            while (it2.hasNext()) {
                ((InterfaceC22247AiR) it2.next()).COQ(mediaResource);
            }
            if (a62.A04 != null) {
                ((C133736Py) C273418w.A0D(a62.A09)).Bgy(A00(a62));
                return;
            }
            return;
        }
        C24750yX.A0O("callback");
        throw C0RU.createAndThrow();
    }

    public static final void A03(A62 a62, boolean z) {
        String str;
        if (a62.A04 != null && z) {
            ((C133736Py) C273418w.A0D(a62.A09)).Bgk(A00(a62));
        }
        C207869ti c207869ti = a62.A00;
        if (c207869ti == null) {
            str = "audioComposerPreviewer";
        } else {
            C54003QlR c54003QlR = c207869ti.A03;
            if (c54003QlR != null) {
                c54003QlR.A0A();
                c207869ti.A03 = null;
            }
            a62.A04 = null;
            A4b a4b = a62.A08;
            if (a4b != null) {
                a4b.A0F = false;
                ((C139016fC) C273418w.A0D(a4b.A05)).A07(a4b.A04);
                A4b.A01(a4b);
                a4b.A08.A00(0.0d);
                return;
            }
            str = "audioComposerRecorder";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public final void A04() {
        this.A04 = null;
        A4b a4b = this.A08;
        if (a4b == null) {
            C24750yX.A0O("audioComposerRecorder");
            throw C0RU.createAndThrow();
        }
        a4b.A0F = false;
        A4b.A01(a4b);
    }

    public final void A05() {
        C207869ti c207869ti = this.A00;
        if (c207869ti == null) {
            C24750yX.A0O("audioComposerPreviewer");
            throw C0RU.createAndThrow();
        }
        C54003QlR c54003QlR = c207869ti.A03;
        if (c54003QlR != null) {
            c54003QlR.A07();
            c207869ti.A04.A01(C0RG.A01, c54003QlR.A04());
        }
    }

    public final void A06() {
        MediaResource mediaResource = this.A04;
        if (mediaResource != null) {
            Integer num = this.A06;
            Integer num2 = C0RG.A0C;
            if (num == num2) {
                C207869ti c207869ti = this.A00;
                if (c207869ti == null) {
                    C24750yX.A0O("audioComposerPreviewer");
                    throw C0RU.createAndThrow();
                }
                C54003QlR c54003QlR = c207869ti.A03;
                if (c54003QlR != null && mediaResource.A0G == c54003QlR.A05()) {
                    C54003QlR c54003QlR2 = c207869ti.A03;
                    if (c54003QlR2 != null) {
                        if (c54003QlR2.A0E()) {
                            c54003QlR2.A09();
                            c207869ti.A04.A01(num2, c54003QlR2.A04());
                            return;
                        } else {
                            c207869ti.A04.A01(C0RG.A00, c54003QlR2.A04());
                            c54003QlR2.A08();
                            return;
                        }
                    }
                    return;
                }
                C54003QlR c54003QlR3 = c207869ti.A03;
                if (c54003QlR3 != null) {
                    c54003QlR3.A0A();
                }
                C54003QlR c54003QlR4 = c207869ti.A03;
                if (c54003QlR4 != null) {
                    c54003QlR4.A06();
                }
                C54003QlR c54003QlRA04 = ((C82503sC) C273418w.A0D(c207869ti.A01)).A04(mediaResource.A0G, null);
                c207869ti.A03 = c54003QlRA04;
                c54003QlRA04.A0B(c207869ti.A02);
                C209229xB c209229xB = c207869ti.A04;
                Integer num3 = C0RG.A00;
                C54003QlR c54003QlR5 = c207869ti.A03;
                if (c54003QlR5 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                c209229xB.A01(num3, c54003QlR5.A04());
            }
        }
    }

    public final void A07() {
        ((C133736Py) C273418w.A0D(this.A09)).Bgu();
        this.A04 = null;
        this.A06 = C0RG.A01;
        ((C82503sC) C273418w.A0D(this.A0A)).A05();
        A4b a4b = this.A08;
        if (a4b == null) {
            C24750yX.A0O("audioComposerRecorder");
            throw C0RU.createAndThrow();
        }
        a4b.A0F = true;
        C139016fC c139016fC = (C139016fC) C273418w.A0D(a4b.A05);
        FbUserSession fbUserSession = a4b.A04;
        C24750yX.A0G(fbUserSession, 0);
        C139016fC.A03(fbUserSession, SUP.A04, c139016fC);
    }

    public final void A08() {
        this.A04 = null;
        this.A06 = C0RG.A01;
        ((C82503sC) C273418w.A0D(this.A0A)).A05();
        this.A03 = this.A02;
        A4b a4b = this.A08;
        if (a4b == null) {
            C24750yX.A0O("audioComposerRecorder");
            throw C0RU.createAndThrow();
        }
        a4b.A0D.clear();
        a4b.A0F = true;
        C139016fC c139016fC = (C139016fC) C273418w.A0D(a4b.A05);
        FbUserSession fbUserSession = a4b.A04;
        C24750yX.A0G(fbUserSession, 0);
        C139016fC.A03(fbUserSession, SUP.A06, c139016fC);
    }

    public final void A09(Context context, InterfaceC22247AiR interfaceC22247AiR, Integer num) {
        C24750yX.A0G(context, 0);
        C199429ba c199429ba = new C199429ba();
        Set setNewSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
        C24750yX.A0C(setNewSetFromMap);
        c199429ba.A00 = setNewSetFromMap;
        setNewSetFromMap.add(interfaceC22247AiR);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = c199429ba;
        this.A07 = num;
        AbstractC272018e.A05(69549);
        FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(context);
        C208609vh c208609vh = new C208609vh(this);
        C24750yX.A0G(fbUserSessionA08, 1);
        A4b a4b = new A4b();
        a4b.A04 = fbUserSessionA08;
        a4b.A08 = c208609vh;
        a4b.A05 = C273318u.A01(context, 148421);
        a4b.A07 = C273318u.A01(context, 16396);
        a4b.A06 = AbstractC93734aB.A0d();
        a4b.A00 = AnonymousClass001.A07(AbstractC272018e.A07(context, 66568));
        AbstractC272018e.A05(67873);
        a4b.A0E = C181788h1.A00(fbUserSessionA08);
        a4b.A0D = AnonymousClass001.A0t();
        a4b.A0C = new APZ(a4b);
        a4b.A0B = new APY(a4b);
        a4b.A0A = new APX(a4b);
        a4b.A09 = new C137926d9(false);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A08 = a4b;
        AbstractC272018e.A05(69548);
        C209229xB c209229xB = new C209229xB(this);
        C207869ti c207869ti = new C207869ti();
        c207869ti.A00 = fbUserSessionA08;
        c207869ti.A04 = c209229xB;
        c207869ti.A01 = C273518x.A00(148438);
        c207869ti.A02 = new C1925395y(c207869ti, 1);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c207869ti;
        A4b a4b2 = this.A08;
        if (a4b2 == null) {
            C24750yX.A0O("audioComposerRecorder");
            throw C0RU.createAndThrow();
        }
        ((C139016fC) C273418w.A0D(a4b2.A05)).A00 = new C21358AIo(a4b2);
        C139016fC c139016fC = (C139016fC) C273418w.A0D(a4b2.A05);
        Integer num2 = a4b2.A09.A09 ? C0RG.A01 : C0RG.A00;
        C24750yX.A0G(num2, 0);
        c139016fC.A01 = num2;
    }

    public final void A0A(Integer num) {
        this.A06 = C0RG.A00;
        C207869ti c207869ti = this.A00;
        if (c207869ti == null) {
            C24750yX.A0O("audioComposerPreviewer");
            throw C0RU.createAndThrow();
        }
        C54003QlR c54003QlR = c207869ti.A03;
        if (c54003QlR != null) {
            c54003QlR.A0A();
            c207869ti.A03 = null;
        }
        this.A05 = num;
        A01(this);
    }
}
