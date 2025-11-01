package p000X;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.model.ChannelMember;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.viewer.MontageViewerFragment;
import com.facebook.messaging.profile.bottomsheet.ProfileBottomSheetFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.stickers.model.Sticker;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.GbN */
/* loaded from: classes7.dex */
public final class C34550GbN implements InterfaceC11980Wo {

    /* renamed from: $t */
    public final int f1814$t;
    public final Object A00;

    @NeverInline
    public C34550GbN(Object obj, int i) {
        this.f1814$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0049  */
    @Override // p000X.InterfaceC11980Wo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C6n(String str, Bundle bundle) {
        HR1 hr1;
        Window window;
        View decorView;
        C34218GDb c34218GDb;
        FbUserSession fbUserSession;
        String str2;
        String str3;
        Window window2;
        View decorView2;
        ThreadSummary threadSummaryA0o;
        C34558GbV c34558GbV;
        switch (this.f1814$t) {
            case 2:
                EGJ egjA0B = MontageViewerFragment.A0B((MontageViewerFragment) this.A00);
                if (egjA0B != null) {
                    egjA0B.A1c();
                    return;
                }
                return;
            case 3:
                ProfileBottomSheetFragment profileBottomSheetFragment = (ProfileBottomSheetFragment) this.A00;
                Dialog dialog = profileBottomSheetFragment.mDialog;
                if (dialog == null || (window = dialog.getWindow()) == null || (decorView = window.getDecorView()) == null) {
                    return;
                }
                Context contextRequireContext = profileBottomSheetFragment.requireContext();
                CHG chg = MigBottomSheetDialogFragment.A00;
                MigColorScheme migColorScheme = profileBottomSheetFragment.A03;
                if (migColorScheme != null) {
                    AbstractC22359AkK.A0g(contextRequireContext).A03(decorView, migColorScheme, AbstractC22354AkF.A0x(profileBottomSheetFragment, 2132020877));
                    c34218GDb = (C34218GDb) C273418w.A0D(profileBottomSheetFragment.A06);
                    fbUserSession = profileBottomSheetFragment.fbUserSession;
                    str2 = "ACCEPT_FRIEND";
                    c34218GDb.A01(fbUserSession, str2);
                    return;
                }
                str3 = "colorScheme";
                C24750yX.A0O(str3);
                throw C0RU.createAndThrow();
            case 4:
                ProfileBottomSheetFragment profileBottomSheetFragment2 = (ProfileBottomSheetFragment) this.A00;
                Dialog dialog2 = profileBottomSheetFragment2.mDialog;
                if (dialog2 == null || (window2 = dialog2.getWindow()) == null || (decorView2 = window2.getDecorView()) == null) {
                    return;
                }
                Context contextRequireContext2 = profileBottomSheetFragment2.requireContext();
                CHG chg2 = MigBottomSheetDialogFragment.A00;
                MigColorScheme migColorScheme2 = profileBottomSheetFragment2.A03;
                if (migColorScheme2 != null) {
                    AbstractC22359AkK.A0g(contextRequireContext2).A03(decorView2, migColorScheme2, AbstractC22354AkF.A0x(profileBottomSheetFragment2, 2132020895));
                    c34218GDb = (C34218GDb) C273418w.A0D(profileBottomSheetFragment2.A06);
                    fbUserSession = profileBottomSheetFragment2.fbUserSession;
                    str2 = "REMOVE_FRIEND";
                    c34218GDb.A01(fbUserSession, str2);
                    return;
                }
                str3 = "colorScheme";
                C24750yX.A0O(str3);
                throw C0RU.createAndThrow();
            case 5:
                C24750yX.A0G(bundle, 1);
                String string = bundle.getString("event_key");
                for (Integer num : C0RG.A00(5)) {
                    if (C24750yX.areEqual(AbstractC33251FmR.A00(num), string)) {
                        if (num != null) {
                            int iIntValue = num.intValue();
                            if (iIntValue == 0) {
                                ((C33858Fx4) this.A00).A00.A0R = bundle.getString("group_name");
                                return;
                            }
                            if (iIntValue == 1) {
                                EnumC25946CKs enumC25946CKsA00 = AbstractC26480CeF.A00(bundle.getString(AbstractC22351AkC.A00(11)));
                                if (enumC25946CKsA00 != null) {
                                    ((C33858Fx4) this.A00).A00.A0N = enumC25946CKsA00;
                                    return;
                                }
                                return;
                            }
                            if (iIntValue == 2) {
                                String string2 = bundle.getString("user_id");
                                if (string2 == null || string2.length() == 0) {
                                    return;
                                }
                                F2m f2m = ((C33858Fx4) this.A00).A00;
                                F2m.A0Q(f2m, string2);
                                F2m.A0N(f2m, f2m.A0P, true);
                                F2m.A0I(f2m);
                                return;
                            }
                            if (iIntValue == 3) {
                                String string3 = bundle.getString("group_name");
                                F2m f2m2 = ((C33858Fx4) this.A00).A00;
                                f2m2.A0R = string3;
                                ImmutableList.Builder builder = ImmutableList.builder();
                                builder.addAll(f2m2.A1A);
                                F2m.A0M(f2m2, ECF.A14(builder, f2m2.A0t.get()));
                                return;
                            }
                            if (iIntValue != 4) {
                                throw C18N.A16();
                            }
                            String string4 = bundle.getString("community_id");
                            if (string4 == null || string4.length() == 0 || (hr1 = ((EVP) ((C33858Fx4) this.A00).A00).A00) == null) {
                                return;
                            }
                            hr1.C5w();
                            return;
                        }
                        return;
                    }
                }
                return;
            case 6:
                C24750yX.A0G(bundle, 1);
                Sticker sticker = (Sticker) bundle.getParcelable("sent_sticker");
                boolean z = bundle.getBoolean("sent_sticker_by_try_again");
                String string5 = bundle.getString("sent_sticker_query", "");
                C24750yX.A0C(string5);
                int i = bundle.getInt("sent_sticker_position");
                if (sticker != null) {
                    ((HOP) this.A00).C7b(sticker, string5, i, z);
                    return;
                }
                return;
            default:
                C24750yX.A0G(bundle, 1);
                User user = (User) bundle.getParcelable("realtime_selected_user");
                ChannelMember channelMember = (ChannelMember) bundle.getParcelable("realtime_selected_channel_member");
                str3 = "viewDataModel";
                if (user != null) {
                    C30604EVu c30604EVu = (C30604EVu) this.A00;
                    int i2 = C30604EVu.A0e;
                    C34558GbV c34558GbV2 = c30604EVu.A05;
                    if (c34558GbV2 != null) {
                        c34558GbV2.A0H(channelMember, user);
                        threadSummaryA0o = ECF.A0o(bundle, "realtime_selected_group_thread");
                        if (threadSummaryA0o == null) {
                            C30604EVu c30604EVu2 = (C30604EVu) this.A00;
                            int i3 = C30604EVu.A0e;
                            C34558GbV c34558GbV3 = c30604EVu2.A05;
                            if (c34558GbV3 != null) {
                                c34558GbV3.A0C(threadSummaryA0o);
                                C30604EVu c30604EVu3 = (C30604EVu) this.A00;
                                int i4 = C30604EVu.A0e;
                                c34558GbV = c30604EVu3.A05;
                                if (c34558GbV != null) {
                                    c34558GbV.A0u = false;
                                    C30604EVu.A0C(c30604EVu3);
                                    return;
                                }
                            }
                        } else {
                            C30604EVu c30604EVu32 = (C30604EVu) this.A00;
                            int i42 = C30604EVu.A0e;
                            c34558GbV = c30604EVu32.A05;
                            if (c34558GbV != null) {
                            }
                        }
                    }
                } else {
                    threadSummaryA0o = ECF.A0o(bundle, "realtime_selected_group_thread");
                    if (threadSummaryA0o == null) {
                    }
                }
                C24750yX.A0O(str3);
                throw C0RU.createAndThrow();
        }
    }
}
