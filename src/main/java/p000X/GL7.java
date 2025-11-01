package p000X;

import android.content.Context;
import android.net.NetworkCapabilities;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.common.networkmonitor.NetworkConnectionMonitor;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.messaging.rtc.incall.impl.links.errormessage.LinkNotActiveDialogFragment;
import com.facebook.messaging.rtc.links.join.JoinVideoChatActivity;
import com.facebook.messaging.rtc.links.join.p065ui.JoinVideoChatData;
import com.facebook.messaging.rtc.links.p066ui.dialog.RoomDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$drawable.C01925;
import com.facebook.rtc.interfaces.LinkLogMetadata;
import java.util.Collections;
import java.util.HashSet;
import java.util.concurrent.TimeUnit;
import kotlin.enums.EnumEntries;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GL7 {
    public Context A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public JoinVideoChatData A07;
    public HM7 A08;

    /* JADX WARN: Removed duplicated region for block: B:81:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0173  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(FbUserSession fbUserSession, GL7 gl7, Throwable th, int i, int i2) {
        boolean zA07;
        int i3;
        String str;
        C09Z c09z;
        if (i < 3) {
            int iMax = Math.max(2000, i2);
            AbstractC93754aD.A0z(gl7.A05).schedule(new RunnableC36090HEg(fbUserSession, gl7, i, iMax), iMax, TimeUnit.MILLISECONDS);
            return;
        }
        C8JM c8jm = (C8JM) AbstractC29061Hl.A04(gl7.A00, fbUserSession, 68187);
        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%s, exception [%s], network connected [%s]", "unable_to_start_room_infra", th != null ? th.getMessage() : null, Boolean.valueOf(FbNetworkManager.A07(gl7.A02.A00)));
        JoinVideoChatData joinVideoChatData = gl7.A07;
        c8jm.A0E("link_resolve_failure", strLocaleSafe, joinVideoChatData.A08, gl7.A02());
        HM7 hm7 = gl7.A08;
        Integer num = C0RG.A0C;
        JoinVideoChatActivity joinVideoChatActivity = (JoinVideoChatActivity) hm7;
        C24750yX.A0G(num, 1);
        Fragment fragmentA0a = joinVideoChatActivity.BH4().A0a("load_link_progress_fragment");
        if ((fragmentA0a instanceof C37430HqV) && (c09z = (C09Z) fragmentA0a) != null) {
            c09z.A10();
        }
        NetworkConnectionMonitor networkConnectionMonitor = (NetworkConnectionMonitor) C273418w.A0D(joinVideoChatActivity.A0F);
        if (joinVideoChatActivity.A00 == null) {
            str = "fbUserSession";
        } else {
            if (C18N.A1X(C1CO.A08(), 36310345011101964L)) {
                NetworkCapabilities networkCapabilities = networkConnectionMonitor.A02;
                if (networkConnectionMonitor.A03 == num && networkCapabilities != null) {
                    zA07 = true;
                    if (!networkCapabilities.hasCapability(16)) {
                    }
                    if (zA07) {
                        String strA0t = C18N.A0t(joinVideoChatActivity, 2132032046);
                        String strA0t2 = C18N.A0t(joinVideoChatActivity, i3);
                        LinkNotActiveDialogFragment linkNotActiveDialogFragment = new LinkNotActiveDialogFragment();
                        Bundle bundleA0G = C18N.A0G();
                        bundleA0G.putCharSequence("dialog_title_key", strA0t);
                        bundleA0G.putCharSequence("dialog_message_key", strA0t2);
                        bundleA0G.putCharSequence("dialog_link_key", null);
                        linkNotActiveDialogFragment.setArguments(bundleA0G);
                        linkNotActiveDialogFragment.A00 = new GUU(joinVideoChatActivity, 9);
                    } else {
                        C273418w.A0G(joinVideoChatActivity.A0B);
                        C0M4 c0m4A0I = AbstractC165607oQ.A0I(joinVideoChatActivity.A0I);
                        MigColorScheme migColorScheme = joinVideoChatActivity.A05;
                        str = "migColorScheme";
                        if (migColorScheme != null) {
                            C33291be c33291be = new C33291be();
                            c33291be.A01 = Integer.valueOf(C01892.meetup_interstitial_image_light);
                            int iA03 = AbstractC22362AkN.A03(c33291be, migColorScheme, C01892.meetup_interstitial_image_dark);
                            c0m4A0I.get();
                            MigColorScheme migColorScheme2 = joinVideoChatActivity.A05;
                            if (migColorScheme2 != null) {
                                C33291be c33291be2 = new C33291be();
                                c33291be2.A01 = Integer.valueOf(C01925.meetup_interstitial_image_placeholder_light);
                                int iA032 = AbstractC22362AkN.A03(c33291be2, migColorScheme2, C01925.meetup_interstitial_image_placeholder_dark);
                                EnumEntries enumEntries = EnumC32453FKv.A01;
                                RoomDialogFragment roomDialogFragment = new RoomDialogFragment();
                                Bundle bundleA0G2 = C18N.A0G();
                                bundleA0G2.putInt("dialog_title_key", 2132032046);
                                bundleA0G2.putInt("dialog_message_key", i3);
                                bundleA0G2.putInt("dialog_image_resid_key", iA03);
                                bundleA0G2.putInt("dialog_placeholder_image_resid_key", iA032);
                                bundleA0G2.putInt("dialog_primary_btn_resid_key", 2132034698);
                                bundleA0G2.putInt("dialog_primary_btn_type_key", 2);
                                roomDialogFragment.setArguments(bundleA0G2);
                                C33878FxS c33878FxS = joinVideoChatActivity.A0J;
                                C24750yX.A0G(c33878FxS, 0);
                                roomDialogFragment.A01 = c33878FxS;
                            }
                        }
                    }
                    if (joinVideoChatActivity.A02 == null) {
                        C24750yX.A0O("roomsJoinActivityHelper");
                        throw C0RU.createAndThrow();
                    }
                    InterfaceC22336Ajx interfaceC22336AjxBKZ = C8oM.A00(gl7.A04).BKZ(joinVideoChatData.A06);
                    interfaceC22336AjxBKZ.Bip("wakeup_infra", AbstractC10760Rg.A0V("retryCount:", i));
                    interfaceC22336AjxBKZ.ATA(th != null ? th.getMessage() : null);
                    return;
                }
                zA07 = false;
                if (zA07) {
                }
                if (joinVideoChatActivity.A02 == null) {
                }
            } else {
                zA07 = FbNetworkManager.A07(networkConnectionMonitor.A01.A00);
            }
            i3 = zA07 ? 2132032045 : 2132032188;
            if (zA07) {
            }
            if (joinVideoChatActivity.A02 == null) {
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static final void A01(GL7 gl7) {
        C273418w.A0G(gl7.A03);
        JoinVideoChatData joinVideoChatData = gl7.A07;
        if (joinVideoChatData.A08 == null) {
            throw AnonymousClass001.A0O();
        }
        HashSet hashSetA0x = AnonymousClass001.A0x();
        HashSet hashSetA0m = ECJ.A0m(joinVideoChatData.A01, "rtcCallVideoOptions", hashSetA0x, hashSetA0x);
        LinkLogMetadata linkLogMetadata = joinVideoChatData.A00;
        if (linkLogMetadata != null) {
            String str = linkLogMetadata.A01;
            String str2 = linkLogMetadata.A02;
            String str3 = linkLogMetadata.A03;
            String str4 = linkLogMetadata.A05;
            long j = linkLogMetadata.A00;
            String strA02 = gl7.A02();
            LinkLogMetadata linkLogMetadata2 = new LinkLogMetadata();
            linkLogMetadata2.A01 = str;
            linkLogMetadata2.A02 = str2;
            linkLogMetadata2.A03 = str3;
            linkLogMetadata2.A04 = strA02;
            linkLogMetadata2.A05 = str4;
            linkLogMetadata2.A00 = j;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        Collections.unmodifiableSet(hashSetA0m);
        throw AnonymousClass001.A0p();
    }

    public final String A02() {
        Integer num = this.A07.A05;
        if (num == null) {
            return "";
        }
        int iIntValue = num.intValue();
        return iIntValue == 1 ? "messenger_dot_com" : iIntValue == 2 ? "m_dot_me" : iIntValue == 4 ? "facebook_dot_com" : iIntValue == 3 ? "msngr_dot_com" : "";
    }

    public final void A03(FbUserSession fbUserSession, int i, int i2) {
        if (C18N.A1X(C1CO.A08(), 36314687222063788L)) {
            ((C32865Fdd) C273418w.A0D(this.A06)).A00(fbUserSession);
            A01(this);
            throw C0RU.createAndThrow();
        }
        InterfaceC22336Ajx interfaceC22336AjxBKZ = C8oM.A00(this.A04).BKZ(this.A07.A06);
        interfaceC22336AjxBKZ.Bir("wakeup_infra");
        C273418w.A0G(this.A01);
        C1RC c1rcA00 = ((C32865Fdd) C273418w.A0D(this.A06)).A00(fbUserSession);
        C273418w.A0J(this.A05, new H8T(fbUserSession, this, interfaceC22336AjxBKZ, i, i2, 1), c1rcA00);
    }
}
