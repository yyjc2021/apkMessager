package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.composer.hotlike.event.HotLikeSendEvent;
import java.util.Map;

/* renamed from: X.61P */
/* loaded from: classes4.dex */
public final class C61P {
    public C77x A00;
    public C61R A01;
    public final FbUserSession A02;

    public C61P(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A02 = fbUserSession;
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [X.7Z6, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.Object] */
    public final boolean A00(String str, boolean z) {
        C61R c61r;
        ?? r3;
        C77x c77x;
        C137236bs c137236bs;
        synchronized (this) {
            c61r = this.A01;
        }
        if (c61r == null) {
            return false;
        }
        FbUserSession fbUserSession = C19p.A07;
        C61O c61o = c61r.A00;
        FbUserSession fbUserSessionA04 = C273418w.A04(c61o.A02);
        String str2 = str == null ? "DEFAULT_HOT_LIKE_EMOJI_STRING" : str;
        Map map = c61o.A06;
        if (!map.containsKey(str2)) {
            return false;
        }
        Object obj = map.get(str2);
        if (obj == null) {
            throw C18N.A0j();
        }
        C6EW c6ew = (C6EW) obj;
        if (z) {
            c6ew.A01.A00();
            map.remove(str2);
            C61O.A00(c61o);
        } else {
            C7ZR c7zr = c6ew.A01;
            C24750yX.A0G(fbUserSessionA04, 0);
            C209179ww c209179ww = c7zr.A00;
            if (c209179ww != null) {
                float f = (float) (c209179ww.A05 ? c209179ww.A02 : c209179ww.A03).A09.A00;
                EnumC1283662o enumC1283662o = f <= 0.37f ? EnumC1283662o.A04 : f <= 0.65f ? EnumC1283662o.A03 : EnumC1283662o.A02;
                C113475Ty c113475Ty = c209179ww.A02;
                float f2 = (float) c113475Ty.A09.A00;
                C113475Ty c113475Ty2 = c209179ww.A03;
                c113475Ty2.A06(f2);
                c113475Ty2.A08(enumC1283662o.sizeVelocityIncrease);
                c113475Ty2.A07(enumC1283662o.sizeEndValue);
                c209179ww.A01.A08(enumC1283662o.rotationVelocity);
                c209179ww.A05 = false;
                c113475Ty.A02();
                int iOrdinal = enumC1283662o.ordinal();
                Integer num = iOrdinal != 0 ? iOrdinal != 1 ? C0RG.A0N : C0RG.A0C : C0RG.A01;
                C61Q c61q = c7zr.A01;
                if (c61q != null) {
                    String str3 = enumC1283662o.stickerId;
                    C24750yX.A0H(num, 0, str3);
                    String str4 = str == null ? "DEFAULT_HOT_LIKE_EMOJI_STRING" : str;
                    C61O c61o2 = c61q.A00;
                    Map map2 = c61o2.A06;
                    AbstractC187088rA abstractC187088rA = (AbstractC187088rA) map2.remove(str4);
                    if (abstractC187088rA == null) {
                        C18960nH.A0G("HotLikeEmitter", "No reference to local hotlike to send");
                    } else {
                        if (str == null) {
                            C7Z6 c7z6 = new C7Z6();
                            r3.A03 = str3;
                            r3 = c7z6;
                        } else {
                            Object obj2 = new Object();
                            r3.A02 = str;
                            r3 = obj2;
                        }
                        map2.remove(str4);
                        C61P c61p = c61o2.A05;
                        r3.A04 = abstractC187088rA.A0A;
                        r3.A01 = num;
                        HotLikeSendEvent hotLikeSendEvent = new HotLikeSendEvent(r3);
                        synchronized (c61p) {
                            c77x = c61p.A00;
                        }
                        if (c77x != null && (c137236bs = (C137236bs) c77x.A00.get()) != null) {
                            AbstractC167517se.A02(c137236bs, hotLikeSendEvent);
                        }
                    }
                }
                c7zr.A02 = false;
            }
        }
        ((C36477HUt) C18N.A0q(c61o.A07)).A03();
        return true;
    }
}
