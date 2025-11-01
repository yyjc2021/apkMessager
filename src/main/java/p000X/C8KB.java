package p000X;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.core.graphics.drawable.IconCompat;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.rtc.incall.impl.notification.NotificationView;
import com.facebook.proxygen.LigerSamplePolicy;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* renamed from: X.8KB */
/* loaded from: classes5.dex */
public final class C8KB {
    public final /* synthetic */ C176198Kj A00;

    public C8KB(C176198Kj c176198Kj) {
        this.A00 = c176198Kj;
    }

    public static void A00(C8KB c8kb, C9Z8 c9z8, CharSequence charSequence) {
        c8kb.A03(new C194939Hi(null, null, null, EnumC45771zl.SIZE_32, null, null, c9z8, charSequence, null, C17700kr.A00, 0, 0, 3000L, false));
    }

    public static void A01(C8KB c8kb, C9Z8 c9z8, CharSequence charSequence) {
        C24750yX.A0C(charSequence);
        c8kb.A03(new C194939Hi(null, null, null, EnumC45771zl.SIZE_32, null, null, c9z8, charSequence, null, C17700kr.A00, 0, 0, 3000L, false));
    }

    public static void A02(C8KB c8kb, C9Z8 c9z8, CharSequence charSequence, Object obj) {
        List listSingletonList = Collections.singletonList(obj);
        C24750yX.A0C(listSingletonList);
        c8kb.A03(new C194939Hi(null, null, null, EnumC45771zl.SIZE_32, null, null, c9z8, charSequence, null, listSingletonList, 0, 0, 3000L, false));
    }

    private boolean A04(C9Z8 c9z8) {
        C190738yU c190738yU;
        C190738yU c190738yU2;
        C194939Hi c194939Hi;
        C176198Kj c176198Kj = this.A00;
        return (!C8r3.A0T(c176198Kj) || (c190738yU = (C190738yU) C8r3.A0O(c176198Kj)) == null || c190738yU.A00 == null || (c190738yU2 = (C190738yU) C8r3.A0O(c176198Kj)) == null || (c194939Hi = c190738yU2.A00) == null || c194939Hi.A09 != c9z8) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:116:0x0048, code lost:
    
        if (r11 != p000X.C9Z8.A1E) goto L172;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A03(C194939Hi c194939Hi) {
        C9Z8 c9z8;
        C9Z8 c9z82;
        C9Z8 c9z83;
        C9Z8 c9z84;
        InterfaceC22323Ajk interfaceC22323Ajk;
        C176198Kj c176198Kj = this.A00;
        if (C18N.A1X(C1CO.A08(), 36316632842317085L)) {
            return;
        }
        C8KB c8kb = c176198Kj.A0D;
        if (c8kb.A04(C9Z8.A0Y)) {
            return;
        }
        if (c8kb.A04(C9Z8.A0y) && c176198Kj.A00 == c194939Hi) {
            return;
        }
        C9Z8 c9z85 = c194939Hi.A09;
        if (!AbstractC165637oT.A1X(c176198Kj.A0A)) {
            if (!AbstractC165627oS.A0v(c176198Kj.A08).A0v()) {
                C24750yX.A0G(c9z85, 0);
                if (c9z85 != C9Z8.A19) {
                }
            }
            AbstractC165607oQ.A0I(c176198Kj.A09).get();
            c176198Kj.A0a(new C190738yU(c194939Hi, true));
            C176198Kj.A00(c176198Kj, c194939Hi);
            if (!C8r3.A0S(c176198Kj) || (interfaceC22323Ajk = (InterfaceC22323Ajk) C8r3.A0N(c176198Kj)) == null) {
                return;
            }
            NotificationView notificationView = (NotificationView) interfaceC22323Ajk;
            notificationView.setTranslationY(notificationView.A00);
            notificationView.setAlpha(0.0f);
            notificationView.A0U(250L);
            return;
        }
        A1C a1c = (A1C) C273418w.A0D(c176198Kj.A07);
        HashSet hashSetA0x = AnonymousClass001.A0x();
        CharSequence charSequence = c194939Hi.A0B;
        HashSet hashSetA0e = AbstractC93764aE.A0e("type", hashSetA0x, hashSetA0x);
        CharSequence charSequence2 = c194939Hi.A0A;
        Set setUnmodifiableSet = Collections.unmodifiableSet(hashSetA0e);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA04 = C273418w.A04(a1c.A06);
        C100474md c100474md = (C100474md) C273418w.A0D(a1c.A03);
        Context context = a1c.A00;
        C24750yX.A0B(context);
        C5V0 c5v0A00 = c100474md.A00(context, fbUserSessionA04, 10064);
        c5v0A00.A08.vibrate = C3lY.A02(EnumC78803lN.A06);
        ((C1518078k) c5v0A00).A03 = 1;
        c5v0A00.A0K(String.valueOf(charSequence));
        c5v0A00.A0L(String.valueOf(charSequence));
        ((C1518078k) c5v0A00).A07 = LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT;
        if (setUnmodifiableSet.contains("type")) {
            c9z8 = c9z85;
        } else {
            if (AbstractC198849aV.A00 == null) {
                if (AbstractC198849aV.A00 == null) {
                    AbstractC198849aV.A00 = C9Z8.A0k;
                }
            }
            c9z8 = AbstractC198849aV.A00;
        }
        c5v0A00.A0A(A1C.A00(a1c, c9z8, "RTC_SHOW_CALL_UI"));
        c5v0A00.A0M(true);
        c5v0A00.A0J(charSequence2 != null ? String.valueOf(charSequence2) : C18N.A0t(context, 2132035497));
        if (setUnmodifiableSet.contains("type")) {
            c9z82 = c9z85;
        } else {
            if (AbstractC198849aV.A00 == null && AbstractC198849aV.A00 == null) {
                AbstractC198849aV.A00 = C9Z8.A0k;
            }
            c9z82 = AbstractC198849aV.A00;
        }
        if (c9z82 != null && c9z82.ordinal() == 37) {
            Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(context.getResources(), AbstractC165617oR.A0D(a1c.A04).A02(EnumC34141dR.A2M));
            if (bitmapDecodeResource != null) {
                c5v0A00.A0D(bitmapDecodeResource);
            }
        }
        if (setUnmodifiableSet.contains("type")) {
            c9z83 = c9z85;
        } else {
            if (AbstractC198849aV.A00 == null && AbstractC198849aV.A00 == null) {
                AbstractC198849aV.A00 = C9Z8.A0k;
            }
            c9z83 = AbstractC198849aV.A00;
        }
        if (c9z83 != null && c9z83.ordinal() == 37) {
            PendingIntent pendingIntentA00 = A1C.A00(a1c, null, "RTC_SHOW_CALL_UI_AND_UNMUTE");
            if (setUnmodifiableSet.contains("type")) {
                c9z84 = c9z85;
            } else {
                if (AbstractC198849aV.A00 == null && AbstractC198849aV.A00 == null) {
                    AbstractC198849aV.A00 = C9Z8.A0k;
                }
                c9z84 = AbstractC198849aV.A00;
            }
            if (c9z84 == null || c9z84.ordinal() != 37) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("RTC notification type not supported, type: [");
                if (!setUnmodifiableSet.contains("type")) {
                    if (AbstractC198849aV.A00 == null && AbstractC198849aV.A00 == null) {
                        AbstractC198849aV.A00 = C9Z8.A0k;
                    }
                    c9z85 = AbstractC198849aV.A00;
                }
                sbA0k.append(c9z85);
                throw AnonymousClass001.A0L(C18P.A0p(sbA0k));
            }
            c5v0A00.A0G(new C125725vt(pendingIntentA00, (IconCompat) null, C18N.A0t(context, 2132032216)).A01());
        }
        AnonymousClass531 anonymousClass531 = (AnonymousClass531) C273418w.A0D(a1c.A05);
        Notification notificationA06 = c5v0A00.A06();
        C24750yX.A0C(notificationA06);
        anonymousClass531.A07(notificationA06, null, 10064);
    }
}
