package com.facebook.messaging.communitymessaging.adminactions.mutememberoptions;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.widget.dialog.SlidingSheetFullScreenDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import java.io.Serializable;
import java.util.BitSet;
import java.util.HashMap;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22360AkL;
import p000X.AbstractC22361AkM;
import p000X.AbstractC22364AkP;
import p000X.AbstractC29061Hl;
import p000X.AbstractC44921yC;
import p000X.AbstractC45281yp;
import p000X.AbstractC62092re;
import p000X.AbstractC88894Cm;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.BXA;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C1289065j;
import p000X.C18P;
import p000X.C1C7;
import p000X.C22497Amb;
import p000X.C24750yX;
import p000X.C25435BwZ;
import p000X.C26302CbB;
import p000X.C26779CjQ;
import p000X.C271918d;
import p000X.C273418w;
import p000X.C28261DSh;
import p000X.C29931Lm;
import p000X.C29961E3c;
import p000X.C41681s6;
import p000X.C4GJ;
import p000X.C52742Wq;
import p000X.C59113TiQ;
import p000X.C93774aF;
import p000X.CVL;
import p000X.D8d;
import p000X.DGL;
import p000X.DTU;
import p000X.InterfaceC36401HRb;
import p000X.InterfaceC83863v3;
import p000X.InterfaceC875145m;
import p000X.InterfaceExecutorC879147r;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class MuteMemberOptionsFragment extends SlidingSheetFullScreenDialogFragment implements InterfaceC83863v3 {
    public static final C26302CbB A0H = new C26302CbB();
    public long A00;
    public long A01;
    public FbUserSession A02;
    public InterfaceC875145m A03;
    public D8d A04;
    public MigColorScheme A05;
    public User A06;
    public ParcelableSecondaryData A07;
    public Long A08;
    public String A09;
    public String A0A;
    public boolean A0C;
    public boolean A0D;
    public LithoView A0E;
    public InterfaceC36401HRb A0F;
    public HashMap A0B = AnonymousClass001.A0w();
    public final C26779CjQ A0G = new C26779CjQ(this);

    public static final LithoView A06(MuteMemberOptionsFragment muteMemberOptionsFragment) {
        String string;
        LithoView lithoView = muteMemberOptionsFragment.A0E;
        String str = "lithoView";
        if (lithoView != null) {
            C41681s6 c41681s6A0I = AbstractC22357AkI.A0I(muteMemberOptionsFragment);
            C25435BwZ c25435BwZ = new C25435BwZ();
            BXA bxa = new BXA(c25435BwZ, c41681s6A0I, 0, 0);
            bxa.A03 = new String[]{"colorScheme", "communityId", "fbUserSession", "groupId", "initialAdminNotes", "initialMuteLengthIndex", "initialRulesMap", "initialSuspendMemberScreenState", "isBulkDeleteMessagesToggled", "isShareWithUserToggled", "isStandaloneCommunity", "listener", "shouldShowBulkDeleteOption", "threadId", "upListener", "user"};
            BitSet bitSetA1D = AbstractC93734aB.A1D(16);
            bxa.A02 = bitSetA1D;
            bxa.A01 = c25435BwZ;
            bxa.A00 = c41681s6A0I;
            bitSetA1D.clear();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            FbUserSession fbUserSession = muteMemberOptionsFragment.A02;
            if (fbUserSession == null) {
                str = "fbUserSession";
            } else {
                c25435BwZ.A00 = fbUserSession;
                bitSetA1D.set(2);
                c25435BwZ.A0E = C1289065j.A00.A03(muteMemberOptionsFragment.A00);
                bitSetA1D.set(10);
                MigColorScheme migColorScheme = muteMemberOptionsFragment.A05;
                if (migColorScheme == null) {
                    str = "colorScheme";
                } else {
                    c25435BwZ.A02 = migColorScheme;
                    bitSetA1D.set(0);
                    InterfaceC36401HRb interfaceC36401HRb = muteMemberOptionsFragment.A0F;
                    if (interfaceC36401HRb == null) {
                        str = "upListener";
                    } else {
                        c25435BwZ.A03 = interfaceC36401HRb;
                        bitSetA1D.set(14);
                        User user = muteMemberOptionsFragment.A06;
                        if (user == null) {
                            str = "user";
                        } else {
                            c25435BwZ.A04 = user;
                            bitSetA1D.set(15);
                            String str2 = muteMemberOptionsFragment.A0A;
                            if (str2 == null) {
                                str = "selectedMuteLengthIndex";
                            } else {
                                c25435BwZ.A08 = str2;
                                bitSetA1D.set(5);
                                String str3 = muteMemberOptionsFragment.A09;
                                if (str3 == null) {
                                    str = "adminNotes";
                                } else {
                                    c25435BwZ.A07 = str3;
                                    bitSetA1D.set(4);
                                    c25435BwZ.A0B = muteMemberOptionsFragment.A0B;
                                    bitSetA1D.set(6);
                                    c25435BwZ.A0D = muteMemberOptionsFragment.A0D;
                                    bitSetA1D.set(9);
                                    c25435BwZ.A01 = muteMemberOptionsFragment.A0G;
                                    bitSetA1D.set(11);
                                    bxa.A2E(true);
                                    C25435BwZ c25435BwZ2 = bxa.A01;
                                    c25435BwZ2.A09 = "primary_bottom_sheet";
                                    BitSet bitSet = bxa.A02;
                                    bitSet.set(7);
                                    c25435BwZ2.A0F = AnonymousClass001.A1N((muteMemberOptionsFragment.A01 > 0L ? 1 : (muteMemberOptionsFragment.A01 == 0L ? 0 : -1)));
                                    bitSet.set(12);
                                    c25435BwZ2.A0C = muteMemberOptionsFragment.A0C;
                                    bitSet.set(8);
                                    c25435BwZ2.A06 = String.valueOf(muteMemberOptionsFragment.A00);
                                    bitSet.set(3);
                                    Long l = muteMemberOptionsFragment.A08;
                                    if (l == null || (string = l.toString()) == null) {
                                        throw AnonymousClass001.A0O();
                                    }
                                    C25435BwZ c25435BwZ3 = bxa.A01;
                                    c25435BwZ3.A05 = string;
                                    BitSet bitSet2 = bxa.A02;
                                    bitSet2.set(1);
                                    c25435BwZ3.A0A = String.valueOf(muteMemberOptionsFragment.A01);
                                    bitSet2.set(13);
                                    AbstractC88894Cm.A05(bitSet2, bxa.A03, 16);
                                    bxa.A0D();
                                    lithoView.A10(bxa.A01);
                                    LithoView lithoView2 = muteMemberOptionsFragment.A0E;
                                    if (lithoView2 != null) {
                                        return lithoView2;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C4C1
    public void A18() {
        AbstractC22359AkK.A1A(requireView(), AbstractC22361AkM.A07(requireActivity()));
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        return "community_silence_member";
    }

    @Override // com.facebook.messaging.widget.dialog.SlidingSheetFullScreenDialogFragment, com.facebook.messaging.widget.dialog.SlidingSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        boolean z;
        int iA02 = C0DX.A02(872040333);
        super.onCreate(bundle);
        String string = requireArguments().getString("selected_mute_length_index");
        if (bundle != null) {
            this.A0A = String.valueOf(bundle.getString("selected_mute_length_index"));
            this.A09 = String.valueOf(bundle.getString("admin_notes"));
            Serializable serializable = bundle.getSerializable("selected_community_rules");
            C24750yX.A0K(serializable, "null cannot be cast to non-null type java.util.HashMap<com.facebook.messaging.communitymessaging.adminactions.mutememberoptions.model.CommunityRule, kotlin.Boolean>");
            this.A0B = (HashMap) serializable;
            this.A0D = bundle.getBoolean("share_with_user");
            z = bundle.getBoolean("delete_recent_messages");
        } else {
            if (string == null) {
                string = "radio_button_tag_24_hr";
            }
            this.A0A = string;
            this.A09 = "";
            z = false;
            this.A0D = false;
        }
        this.A0C = z;
        Bundle bundleRequireArguments = requireArguments();
        Parcelable parcelable = bundleRequireArguments.getParcelable("user");
        if (parcelable == null) {
            IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
            C0DX.A08(-1530210000, iA02);
            throw illegalStateExceptionA0O;
        }
        this.A06 = (User) parcelable;
        this.A08 = AbstractC22356AkH.A0j(bundleRequireArguments, "community_id");
        this.A00 = bundleRequireArguments.getLong("group_id");
        this.A07 = (ParcelableSecondaryData) bundleRequireArguments.getParcelable("extra_data");
        this.A01 = bundleRequireArguments.getLong("thread_id");
        this.A02 = C18P.A0L(this);
        C0DX.A08(-1522320925, iA02);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x007d  */
    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C93774aF c93774aF;
        Window window;
        LithoView lithoView;
        String str;
        int iA02 = C0DX.A02(-1515891739);
        this.A0E = AbstractC22360AkL.A0Q(this);
        this.A0F = C28261DSh.A00(this, 43);
        this.A05 = AbstractC22354AkF.A0j(AbstractC22364AkP.A0K(this));
        D8d d8dA0X = AbstractC22359AkK.A0X();
        this.A04 = d8dA0X;
        if (d8dA0X == null) {
            str = "adminActionsUiHelper";
        } else {
            if (this.A02 != null) {
                Activity activityA1J = A1J();
                C24750yX.A0C(activityA1J);
                Dialog dialog = this.mDialog;
                MigColorScheme migColorScheme = this.A05;
                String str2 = "colorScheme";
                if (migColorScheme != null) {
                    boolean zA1N = A1N();
                    C271918d c271918dA00 = C271918d.A00(49152);
                    if (dialog != null) {
                        c93774aF = (C93774aF) c271918dA00.get();
                        window = dialog.getWindow();
                        if (window == null) {
                            throw AnonymousClass001.A0O();
                        }
                    } else {
                        if (zA1N) {
                            c93774aF = (C93774aF) c271918dA00.get();
                            window = activityA1J.getWindow();
                        }
                        lithoView = this.A0E;
                        if (lithoView != null) {
                            str = "lithoView";
                        } else {
                            MigColorScheme migColorScheme2 = this.A05;
                            if (migColorScheme2 != null) {
                                C18P.A11(lithoView, migColorScheme2);
                                Context contextA02 = AbstractC22354AkF.A02(this, 100103);
                                FbUserSession fbUserSession = this.A02;
                                if (fbUserSession == null) {
                                    str2 = "fbUserSession";
                                } else {
                                    long j = this.A00;
                                    CVL cvl = new CVL();
                                    cvl.A01 = contextA02;
                                    cvl.A03 = fbUserSession;
                                    cvl.A00 = j;
                                    cvl.A04 = AbstractC29061Hl.A00(contextA02, fbUserSession, 65699);
                                    cvl.A02 = AbstractC22352AkD.A0A();
                                    cvl.A05 = AbstractC22354AkF.A0J();
                                    C22497Amb c22497Amb = new C22497Amb(cvl, 4);
                                    cvl.A06 = c22497Amb;
                                    Integer num = C1C7.A00;
                                    AbstractC45281yp.A00(c22497Amb, (C4GJ) new C29931Lm(contextA02, fbUserSession, 16585).get());
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    cvl.A00 = this.A00;
                                    C52742Wq c52742Wq = (C52742Wq) C273418w.A0D(cvl.A04);
                                    long j2 = cvl.A00;
                                    DTU dtu = DTU.A00;
                                    InterfaceExecutorC879147r interfaceExecutorC879147rARm = c52742Wq.mMailboxApiHandleMetaProvider.ARm(0);
                                    MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                                    MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, dtu);
                                    AbstractC22360AkL.A1J(mailboxFutureImplA04, mailboxFutureImplA06, interfaceExecutorC879147rARm, new C59113TiQ(c52742Wq, mailboxFutureImplA06, mailboxFutureImplA04, 3, j2), false);
                                    DGL.A00(this, cvl.A02, C29961E3c.A00(this, 4), 7);
                                    FrameLayout frameLayoutA0K = AbstractC22358AkJ.A0K(this);
                                    MigColorScheme migColorScheme3 = this.A05;
                                    if (migColorScheme3 != null) {
                                        frameLayoutA0K.setBackgroundColor(migColorScheme3.BHB());
                                        frameLayoutA0K.addView(A06(this));
                                        C0DX.A08(210133940, iA02);
                                        return frameLayoutA0K;
                                    }
                                }
                            }
                        }
                    }
                    c93774aF.A02(window, migColorScheme);
                    lithoView = this.A0E;
                    if (lithoView != null) {
                    }
                }
                C24750yX.A0O(str2);
                throw C0RU.createAndThrow();
            }
            str = "fbUserSession";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        String str;
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        String str2 = this.A0A;
        if (str2 == null) {
            str = "selectedMuteLengthIndex";
        } else {
            bundle.putString("selected_mute_length_index", str2);
            String str3 = this.A09;
            if (str3 != null) {
                bundle.putString("admin_notes", str3);
                bundle.putSerializable("selected_community_rules", this.A0B);
                bundle.putBoolean("share_with_user", this.A0D);
                bundle.putBoolean("delete_recent_messages", this.A0C);
                return;
            }
            str = "adminNotes";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.messaging.widget.dialog.SlidingSheetDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Window window;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        try {
            this.A03 = AbstractC44921yC.A00(view);
        } catch (IllegalStateException unused) {
        }
        Dialog dialog = this.mDialog;
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setSoftInputMode(16);
    }
}
