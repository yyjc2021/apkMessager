package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.ViewGroup;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.logging.storyevent.MessengerStoryViewerLoggerData;
import com.facebook.messaging.montage.model.cards.MontageMusicSticker;
import com.facebook.messaging.montage.model.montageattribution.Entity;
import com.facebook.messaging.montage.model.montageattribution.EntityAtRange;
import com.facebook.messaging.montage.model.montageattribution.EntityWithImage;
import com.facebook.messaging.montage.model.montageattribution.Image;
import com.facebook.messaging.montage.model.montageattribution.ImageAtRange;
import com.facebook.messaging.montage.model.montageattribution.MontageAttributionData;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

/* renamed from: X.EIy */
/* loaded from: classes7.dex */
public final class C30341EIy {
    public final C273418w A00 = C273518x.A00(83181);
    public final C273418w A01 = AbstractC165607oQ.A0L();

    public static final String A00(MontageAttributionData montageAttributionData) {
        Image image;
        ImmutableList immutableList = montageAttributionData.A00;
        if (immutableList != null) {
            ArrayList<String> arrayListA1R = AnonymousClass177.A1R(immutableList);
            Iterator<E> it = immutableList.iterator();
            while (it.hasNext()) {
                EntityWithImage entityWithImage = ((ImageAtRange) it.next()).A02;
                arrayListA1R.add((entityWithImage == null || (image = entityWithImage.A00) == null) ? null : image.A00);
            }
            for (String str : arrayListA1R) {
                if (str != null) {
                    return str;
                }
            }
        }
        return null;
    }

    public static final void A01(Context context, FbUserSession fbUserSession, MessengerStoryViewerLoggerData messengerStoryViewerLoggerData, MontageMusicSticker montageMusicSticker, MontageAttributionData montageAttributionData, C27501CwE c27501CwE, C30341EIy c30341EIy, String str, String str2) {
        Long l;
        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), C18M.A00(1940));
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("action_detail", "story_link_attribution_click");
            ECH.A1G(c62112rgA0A, "link_url", str2, str);
            c62112rgA0A.A7f(C18M.A00(15), C18O.A0e());
            c62112rgA0A.A7f("pigeon_reserved_keyword_module", "snack_actions");
            c62112rgA0A.Beo();
        }
        if (messengerStoryViewerLoggerData != null && (l = messengerStoryViewerLoggerData.A04) != null) {
            C0M4 c0m4 = c30341EIy.A01.A00;
            QuickPerformanceLogger quickPerformanceLoggerA0W = C18N.A0W(c0m4);
            int iLongValue = (int) l.longValue();
            quickPerformanceLoggerA0W.markerStart(481245703, iLongValue);
            C18N.A0W(c0m4).markerAnnotate(481245703, iLongValue, "attribution_music", "assets_DO_NOT_HARDCODE/facebook_icons/music_filled_12_fds-white".equals(A00(montageAttributionData)));
            C18N.A0W(c0m4).markerAnnotate(481245703, iLongValue, "url", str2);
        }
        if (montageMusicSticker != null && c27501CwE != null && "assets_DO_NOT_HARDCODE/facebook_icons/music_filled_12_fds-white".equals(A00(montageAttributionData)) && C18N.A1X(C273418w.A09(c30341EIy.A00), 36323204142223368L) && C18N.A1X(C1CO.A08(), 36323204142616589L)) {
            c27501CwE.A00(montageMusicSticker, true);
        } else {
            c30341EIy.A02(context, fbUserSession, messengerStoryViewerLoggerData, str2);
        }
    }

    public final void A02(Context context, FbUserSession fbUserSession, MessengerStoryViewerLoggerData messengerStoryViewerLoggerData, String str) {
        C10E c10eA0A;
        Long l;
        Long l2;
        C24750yX.A0G(fbUserSession, 0);
        Intent intentA0C = AbstractC93734aB.A0C();
        C271918d c271918dA00 = C271918d.A00(101122);
        C271918d c271918dA002 = C271918d.A00(100025);
        Uri uriA04 = null;
        try {
            uriA04 = C0C4.A04(str);
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        intentA0C.setData(uriA04);
        c271918dA002.get();
        GM0.A00(intentA0C);
        EnumC143056mU enumC143056mU = messengerStoryViewerLoggerData != null ? messengerStoryViewerLoggerData.A01 : null;
        EnumC143056mU enumC143056mU2 = EnumC143056mU.A0Y;
        if (enumC143056mU == enumC143056mU2) {
            QSj.A01(EnumC52201Pfj.A08, String.valueOf(messengerStoryViewerLoggerData.A04), String.valueOf(messengerStoryViewerLoggerData.A02), String.valueOf(messengerStoryViewerLoggerData.A00), messengerStoryViewerLoggerData.A05);
        }
        boolean zA1S = AnonymousClass001.A1S(C10C.A00(context, intentA0C, C18O.A0M()));
        if (messengerStoryViewerLoggerData != null && (l2 = messengerStoryViewerLoggerData.A04) != null) {
            C0M4 c0m4 = this.A01.A00;
            QuickPerformanceLogger quickPerformanceLoggerA0W = C18N.A0W(c0m4);
            int iLongValue = (int) l2.longValue();
            quickPerformanceLoggerA0W.markerAnnotate(481245703, iLongValue, "intent_can_launch_internal", zA1S);
            C18N.A0W(c0m4).markerPoint(481245703, iLongValue, "intent_check");
        }
        if (zA1S) {
            if (messengerStoryViewerLoggerData != null && messengerStoryViewerLoggerData.A01 != enumC143056mU2) {
                ((C34351GJl) C273418w.A0D(((FwR) c271918dA00.get()).A00)).A01(EnumC81693qi.A1W, C2KN.A05, C2KO.A06, C2KS.A12, messengerStoryViewerLoggerData);
            }
            c10eA0A = C18O.A0M();
        } else {
            c10eA0A = C09a.A00().A0A();
        }
        boolean zA0B = c10eA0A.A0B(context, intentA0C);
        if (messengerStoryViewerLoggerData == null || (l = messengerStoryViewerLoggerData.A04) == null) {
            return;
        }
        C273418w.A0C(this.A01).markerEnd(481245703, (int) l.longValue(), zA0B ? (short) 2 : (short) 3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:70:0x008b, code lost:
    
        if (r31 != null) goto L72;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:64:0x005d A[PHI: r13
      0x005d: PHI (r13v1 java.lang.String) = (r13v0 java.lang.String), (r13v4 java.lang.String) binds: [B:47:0x001f, B:63:0x005b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A03(Context context, ViewGroup viewGroup, TextView textView, FbUserSession fbUserSession, MessengerStoryViewerLoggerData messengerStoryViewerLoggerData, MontageMusicSticker montageMusicSticker, MontageAttributionData montageAttributionData, C27501CwE c27501CwE, C4A5 c4a5, String str) {
        String str2;
        C24750yX.A0G(fbUserSession, 0);
        C18O.A1M(textView, 2, c4a5);
        C24750yX.A0G(str, 6);
        ImmutableList immutableList = montageAttributionData.A01;
        String str3 = null;
        if (immutableList != null) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            Iterator<E> it = immutableList.iterator();
            while (it.hasNext()) {
                Entity entity = ((EntityAtRange) it.next()).A02;
                if (entity != null && (str2 = entity.A01) != null) {
                    arrayListA0t.add(str2);
                }
            }
            ListIterator listIteratorA0z = AbstractC93744aC.A0z(arrayListA0t);
            while (true) {
                if (!listIteratorA0z.hasPrevious()) {
                    break;
                }
                Object objPrevious = listIteratorA0z.previous();
                if (((String) objPrevious).length() > 0) {
                    str3 = objPrevious;
                    break;
                }
            }
            str3 = str3;
            if (str3 == null) {
                if ("assets_DO_NOT_HARDCODE/facebook_icons/music_filled_12_fds-white".equals(A00(montageAttributionData)) && C18N.A1X(C273418w.A09(this.A00), 36323204142223368L)) {
                    if (C18N.A1V(C1DO.A0A, C1CO.A08(), 36323204142616589L)) {
                    }
                }
                return false;
            }
        }
        textView.setOnClickListener(new ViewOnClickListenerC30339EIv(context, fbUserSession, messengerStoryViewerLoggerData, montageMusicSticker, montageAttributionData, c27501CwE, this, str, str3, 0));
        if (C18N.A1X(c4a5, 72341633110121824L) && viewGroup != null) {
            viewGroup.setOnClickListener(new ViewOnClickListenerC30339EIv(context, fbUserSession, messengerStoryViewerLoggerData, montageMusicSticker, montageAttributionData, c27501CwE, this, str, str3, 1));
        }
        return true;
    }
}
