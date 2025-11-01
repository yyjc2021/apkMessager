package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.chatheads.view.bubble.BubbleView;
import com.facebook.contacts.server.UploadContactsResult;
import com.facebook.contacts.upload.messenger.MessengerContactUploadHelper;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;

/* renamed from: X.S1d, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56334S1d implements C4LW {

    /* renamed from: $t */
    public final int f3310$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public C56334S1d(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f3310$t = i;
        this.A00 = obj4;
        this.A03 = obj3;
        this.A02 = obj;
        this.A01 = obj2;
    }

    public static void A00(TDE tde, HT4 ht4, int i) {
        C58462jc c58462jc = (C58462jc) ht4.A0L(951526432, C58462jc.class, i);
        if (c58462jc != null) {
            tde.A03 = String.valueOf(c58462jc.getIntValue(-1799750002));
            tde.A04 = String.valueOf(c58462jc.A0t(139876762));
        }
    }

    public static void A01(C56334S1d c56334S1d, Object obj) {
        String strA00 = AbstractC44809L6o.A00(394);
        Bundle bundle = new Bundle();
        bundle.putParcelable("matched_contact", new UploadContactsResult(strA00, ImmutableList.copyOf(((A1n) c56334S1d.A00).A07.values())));
        ((U9O) c56334S1d.A01).CYH(bundle, obj);
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        switch (this.f3310$t) {
            case 0:
            case 1:
                ((U9O) this.A01).onFailure(th);
                break;
            default:
                if (!(th instanceof CancellationException)) {
                    C56319S0n c56319S0n = (C56319S0n) this.A00;
                    int i = C56319S0n.A1m;
                    c56319S0n.A0T.softReport("ChatHeadWindowManager", "Got exception opening chat head popup space", th);
                }
                ThreadKey threadKey = (ThreadKey) this.A02;
                if (threadKey != null) {
                    C56319S0n c56319S0n2 = (C56319S0n) this.A00;
                    int i2 = C56319S0n.A1m;
                    C139736gO c139736gOA0Y = AbstractC56224RyX.A0Y(c56319S0n2);
                    FbUserSession fbUserSession = c56319S0n2.A0L;
                    C24750yX.A0G(fbUserSession, 0);
                    C139736gO.A04(fbUserSession, c139736gOA0Y, threadKey, "CHAT_HEAD_ANIMATION_CALLBACK_FAILED");
                }
                ((AbstractC62992t9) this.A01).cancel(false);
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a3  */
    @Override // p000X.C4LW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) throws Throwable {
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        C56319S0n c56319S0n;
        ThreadKey threadKey;
        C139736gO c139736gOA0Y;
        FbUserSession fbUserSession;
        String str;
        ThreadKey threadKey2;
        try {
            switch (this.f3310$t) {
                case 0:
                    AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                    obj3 = null;
                    obj3 = null;
                    obj3 = null;
                    obj3 = null;
                    if (abstractC1519679d != null && (obj4 = abstractC1519679d.A03) != null) {
                        C58462jc c58462jc = (C58462jc) obj4;
                        C58462jc c58462jc2 = (C58462jc) c58462jc.A0L(1333734487, C58462jc.class, 1921750813);
                        if (c58462jc2 != null && c58462jc2.A0t(1661853540) != null) {
                            C58355TBh c58355TBh = new C58355TBh((C58462jc) c58462jc.A0L(1333734487, C58462jc.class, 1921750813), c58462jc);
                            try {
                                A1n a1n = (A1n) this.A00;
                                MessengerContactUploadHelper messengerContactUploadHelper = a1n.A02;
                                ImmutableList immutableListA1K = c58462jc.A1K(1920732580, 428991157);
                                ImmutableList.Builder builder = ImmutableList.builder();
                                C4GG it = immutableListA1K.iterator();
                                while (it.hasNext()) {
                                    C58462jc c58462jc3 = (C58462jc) it.next();
                                    TDE tde = new TDE();
                                    ImmutableList.Builder builder2 = ImmutableList.builder();
                                    String strA0t = c58462jc3.A0t(1054899524);
                                    if (strA0t != null) {
                                        tde.A01 = AbstractC26234CZr.A00(strA0t.toUpperCase(Locale.US));
                                    }
                                    A00(tde, c58462jc3, 1506583551);
                                    String strA0t2 = c58462jc3.A0t(-573430544);
                                    if (strA0t2 != null) {
                                        tde.A02 = AbstractC47131Mcr.A00(strA0t2.toUpperCase());
                                    }
                                    ImmutableList immutableListA1K2 = c58462jc3.A1K(-1498335506, 1034512481);
                                    if (immutableListA1K2 != null) {
                                        C4GG it2 = immutableListA1K2.iterator();
                                        while (it2.hasNext()) {
                                            C58462jc c58462jc4 = (C58462jc) it2.next();
                                            TAJ taj = new TAJ(messengerContactUploadHelper);
                                            c58462jc4.A0t(1865269620);
                                            c58462jc4.A0t(2043344200);
                                            builder2.add((Object) taj);
                                        }
                                    }
                                    tde.A00 = builder2.build();
                                    builder.add((Object) tde);
                                }
                                ImmutableList immutableListBuild = builder.build();
                                List list = ((C58409TDo) this.A03).A09;
                                A1n.A00((FbUserSession) this.A02, a1n, immutableListBuild, MessengerContactUploadHelper.A01(list != null ? ImmutableList.copyOf((Collection) list) : null));
                                obj3 = c58355TBh;
                            } catch (Throwable th) {
                                th = th;
                                obj2 = c58355TBh;
                                A01(this, obj2);
                                throw th;
                            }
                        }
                    }
                    A01(this, obj3);
                    return;
                case 1:
                    AbstractC1519679d abstractC1519679d2 = (AbstractC1519679d) obj;
                    obj3 = null;
                    obj3 = null;
                    if (abstractC1519679d2 != null && (obj5 = abstractC1519679d2.A03) != null) {
                        C58462jc c58462jc5 = (C58462jc) obj5;
                        TAH tah = new TAH(c58462jc5);
                        try {
                            A1n a1n2 = (A1n) this.A00;
                            MessengerContactUploadHelper messengerContactUploadHelper2 = a1n2.A02;
                            ImmutableList immutableListA0c = c58462jc5.A0c(1920732580, C58462jc.class, -1704356352);
                            ImmutableList.Builder builder3 = ImmutableList.builder();
                            C4GG it3 = immutableListA0c.iterator();
                            while (it3.hasNext()) {
                                C58462jc c58462jc6 = (C58462jc) it3.next();
                                TDE tde2 = new TDE();
                                ImmutableList.Builder builder4 = ImmutableList.builder();
                                String strA0t3 = c58462jc6.A0t(1054899524);
                                if (strA0t3 != null) {
                                    tde2.A01 = AbstractC26234CZr.A00(strA0t3.toUpperCase(Locale.US));
                                }
                                A00(tde2, c58462jc6, 123883046);
                                String strA0t4 = c58462jc6.A0t(-573430544);
                                if (strA0t4 != null) {
                                    tde2.A02 = AbstractC47131Mcr.A00(strA0t4.toUpperCase(Locale.US));
                                }
                                ImmutableList immutableListA0c2 = c58462jc6.A0c(-1498335506, C58462jc.class, -2067429927);
                                if (immutableListA0c2 != null) {
                                    C4GG it4 = immutableListA0c2.iterator();
                                    while (it4.hasNext()) {
                                        C58462jc c58462jc7 = (C58462jc) it4.next();
                                        TAJ taj2 = new TAJ(messengerContactUploadHelper2);
                                        c58462jc7.A0t(1865269620);
                                        c58462jc7.A0t(2043344200);
                                        builder4.add((Object) taj2);
                                    }
                                }
                                tde2.A00 = builder4.build();
                                builder3.add((Object) tde2);
                            }
                            ImmutableList immutableListBuild2 = builder3.build();
                            List list2 = ((C58405TDk) this.A03).A08;
                            A1n.A00((FbUserSession) this.A02, a1n2, immutableListBuild2, MessengerContactUploadHelper.A01(list2 != null ? ImmutableList.copyOf((Collection) list2) : null));
                            obj3 = tah;
                        } catch (Throwable th2) {
                            th = th2;
                            obj2 = tah;
                            A01(this, obj2);
                            throw th;
                        }
                    }
                    A01(this, obj3);
                    return;
                case 2:
                    c56319S0n = (C56319S0n) this.A00;
                    int i = C56319S0n.A1m;
                    if (c56319S0n.A1e || !c56319S0n.A1g) {
                        threadKey = (ThreadKey) this.A02;
                        if (threadKey != null) {
                            return;
                        }
                        c139736gOA0Y = AbstractC56224RyX.A0Y(c56319S0n);
                        fbUserSession = c56319S0n.A0L;
                        C24750yX.A0G(fbUserSession, 0);
                        str = "CHAT_HEAD_ANIMATION_EARLY_RETURN";
                    } else {
                        C56319S0n.A0S((SUL) this.A03, c56319S0n);
                        ((AbstractC62992t9) this.A01).set(null);
                        BubbleView bubbleView = c56319S0n.A0S;
                        C0CO.A02(bubbleView);
                        AbstractC186008pI.A00(bubbleView);
                        BubbleView bubbleView2 = c56319S0n.A0S;
                        if (bubbleView2 == null || bubbleView2.getVisibility() == 0) {
                            return;
                        }
                        c56319S0n.A0S.setVisibility(0);
                        threadKey = (ThreadKey) this.A02;
                        if (threadKey == null) {
                            return;
                        }
                        c139736gOA0Y = AbstractC56224RyX.A0Y(c56319S0n);
                        fbUserSession = c56319S0n.A0L;
                        C24750yX.A0G(fbUserSession, 0);
                        str = "CHAT_HEAD_FLAKY_UI_EVENT";
                    }
                    C139736gO.A04(fbUserSession, c139736gOA0Y, threadKey, str);
                    return;
                default:
                    c56319S0n = (C56319S0n) this.A00;
                    int i2 = C56319S0n.A1m;
                    if (!c56319S0n.A1e && c56319S0n.A1g) {
                        C56319S0n.A0S((SUL) this.A03, c56319S0n);
                        ((AbstractC62992t9) this.A01).set(null);
                        BubbleView bubbleView3 = c56319S0n.A0S;
                        C0CO.A02(bubbleView3);
                        AbstractC186008pI.A00(bubbleView3);
                        BubbleView bubbleView4 = c56319S0n.A0S;
                        if (bubbleView4 != null && bubbleView4.getVisibility() != 0 && (threadKey2 = (ThreadKey) this.A02) != null) {
                            C139736gO c139736gOA0Y2 = AbstractC56224RyX.A0Y(c56319S0n);
                            FbUserSession fbUserSession2 = c56319S0n.A0L;
                            C24750yX.A0G(fbUserSession2, 0);
                            C139736gO.A04(fbUserSession2, c139736gOA0Y2, threadKey2, "CHAT_HEAD_FLAKY_UI_EVENT");
                        }
                        C126495xU.A01.A00((ThreadKey) this.A02);
                        return;
                    }
                    threadKey = (ThreadKey) this.A02;
                    if (threadKey != null) {
                    }
                    break;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
