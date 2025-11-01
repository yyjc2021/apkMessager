package com.facebook.messaging.mutators;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.dialog.ConfirmActionDialogFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.orca.R;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import p000X.AbstractC165617oR;
import p000X.AbstractC165627oS;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22357AkI;
import p000X.AbstractC272018e;
import p000X.AbstractC29061Hl;
import p000X.AbstractC62092re;
import p000X.AbstractC62122ri;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C0A8;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C0X0;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1C4;
import p000X.C1C7;
import p000X.C1CO;
import p000X.C1ER;
import p000X.C22724AqU;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C27791Ba;
import p000X.C30259EFm;
import p000X.C32939FfX;
import p000X.C34114G6i;
import p000X.C34213GCu;
import p000X.C34559GbW;
import p000X.C34820Gfu;
import p000X.C35291fi;
import p000X.C35681Gye;
import p000X.C48332Ba;
import p000X.C4GJ;
import p000X.C4MP;
import p000X.C52742Wq;
import p000X.ECF;
import p000X.ECG;
import p000X.ECH;
import p000X.ECI;
import p000X.ECJ;
import p000X.EPY;
import p000X.EZ1;
import p000X.G5D;
import p000X.GDQ;
import p000X.GJZ;
import p000X.HE4;
import p000X.HNI;
import p000X.InterfaceC36376HQb;
import p000X.InterfaceC83863v3;
import p000X.InterfaceExecutorC879147r;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class DeleteThreadDialogFragment extends ConfirmActionDialogFragment {
    public static final C34114G6i A0L = new C34114G6i();
    public FbUserSession A00;
    public C1ER A01;
    public C34820Gfu A02;
    public C273418w A03;
    public C273418w A04;
    public InterfaceC36376HQb A05;
    public HNI A06;
    public C32939FfX A07;
    public ImmutableList A08;
    public String A09;
    public String A0A;
    public String A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public final C273418w A0H = AbstractC93734aB.A0W();
    public final C273418w A0K = ECG.A0G();
    public final Context A0F = FbInjector.A00();
    public final C273418w A0J = C273318u.A02(this, 100052);
    public final C273418w A0I = C27791Ba.A01(this, 100432);
    public final C273418w A0G = AbstractC22354AkF.A0G();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A06(DeleteThreadDialogFragment deleteThreadDialogFragment) {
        View viewA0B;
        String str;
        View viewFindViewById;
        if (deleteThreadDialogFragment.A01 == null) {
            Fragment fragment = deleteThreadDialogFragment.mParentFragment;
            if (fragment != null) {
                viewA0B = fragment.requireView();
            } else {
                FragmentActivity activity = deleteThreadDialogFragment.getActivity();
                if (activity != null) {
                    viewA0B = ECF.A0B(activity);
                } else {
                    C18960nH.A0E("DeleteThreadDialogFragment", "Not attached to an activity.");
                    viewA0B = null;
                }
            }
            View view = null;
            if (viewA0B != null && (viewFindViewById = viewA0B.findViewById(R.id._name_removed__res_0x7f0b07fb)) != null && viewFindViewById.getVisibility() == 0) {
                view = viewFindViewById;
            }
            InterfaceC36376HQb interfaceC36376HQb = deleteThreadDialogFragment.A05;
            if (interfaceC36376HQb != null) {
                interfaceC36376HQb.Bzm();
            }
            C35291fi c35291fiA08 = ECH.A08(deleteThreadDialogFragment.A0K);
            if (EPY.A00 == null) {
                synchronized (EPY.class) {
                    if (EPY.A00 == null) {
                        EPY.A00 = new EPY(c35291fiA08);
                    }
                }
            }
            AbstractC62122ri abstractC62122riA0G = ECF.A0G(EPY.A00, "delete_thread");
            if (abstractC62122riA0G.A0C()) {
                Fragment fragment2 = deleteThreadDialogFragment.mParentFragment;
                if (fragment2 instanceof InterfaceC83863v3) {
                    C24750yX.A0K(fragment2, "null cannot be cast to non-null type com.facebook.analytics.tagging.AnalyticsModuleProvider");
                    LifecycleOwner lifecycleOwner = deleteThreadDialogFragment.mParentFragment;
                    C24750yX.A0K(lifecycleOwner, "null cannot be cast to non-null type com.facebook.analytics.tagging.AnalyticsModuleProvider");
                    abstractC62122riA0G.A09("pigeon_reserved_keyword_module", ((InterfaceC83863v3) lifecycleOwner).AYw());
                }
                ImmutableList immutableList = deleteThreadDialogFragment.A08;
                if (immutableList != null) {
                    abstractC62122riA0G.A05(immutableList, "thread_key");
                    abstractC62122riA0G.A03();
                    if (deleteThreadDialogFragment.A0E) {
                        C34213GCu c34213GCu = (C34213GCu) C273418w.A0D(deleteThreadDialogFragment.A0J);
                        FbUserSession fbUserSession = deleteThreadDialogFragment.A00;
                        if (fbUserSession != null) {
                            ImmutableList immutableList2 = deleteThreadDialogFragment.A08;
                            if (immutableList2 != null) {
                                C1ER c1erA00 = c34213GCu.A00(fbUserSession, new EZ1(2, viewA0B, view, deleteThreadDialogFragment), immutableList2, deleteThreadDialogFragment.A0D);
                                deleteThreadDialogFragment.A01 = c1erA00;
                                C34820Gfu c34820Gfu = deleteThreadDialogFragment.A02;
                                if (c34820Gfu != null) {
                                    C24750yX.A0F(c1erA00.A05(c34820Gfu));
                                    return;
                                }
                                str = "dialogBasedProgressIndicator";
                            }
                        }
                        str = "fbUserSession";
                    } else {
                        C22724AqU c22724AqUA0a = AbstractC165627oS.A0a();
                        String str2 = deleteThreadDialogFragment.A0A;
                        HashMap mapA15 = str2 != null ? ECI.A15("entry_point", str2) : null;
                        String str3 = deleteThreadDialogFragment.A09;
                        if (str3 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        ImmutableList immutableList3 = deleteThreadDialogFragment.A08;
                        if (immutableList3 != null) {
                            c22724AqUA0a.A03(new CommunityMessagingLoggerModel(null, null, str3, null, AbstractC22353AkE.A0x((ThreadKey) immutableList3.get(0)), null, "channel_delete_admin", "messenger", null, null, null, mapA15));
                            C34820Gfu c34820Gfu2 = deleteThreadDialogFragment.A02;
                            if (c34820Gfu2 != null) {
                                c34820Gfu2.ABM();
                                C34213GCu c34213GCu2 = (C34213GCu) C273418w.A0D(deleteThreadDialogFragment.A0J);
                                FbUserSession fbUserSession2 = deleteThreadDialogFragment.A00;
                                if (fbUserSession2 != null) {
                                    ImmutableList immutableList4 = deleteThreadDialogFragment.A08;
                                    if (immutableList4 != null) {
                                        ThreadKey threadKey = (ThreadKey) AbstractC93744aC.A0g(immutableList4, 0);
                                        C24750yX.A0G(threadKey, 1);
                                        C273418w c273418wA0F = AbstractC22354AkF.A0F();
                                        MutableLiveData mutableLiveDataA0A = AbstractC22352AkD.A0A();
                                        C52742Wq c52742Wq = new C52742Wq((C4GJ) C1C7.A02(null, fbUserSession2, 16585));
                                        C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession2, 100187);
                                        C273418w c273418wA022 = AbstractC29061Hl.A02(fbUserSession2, 49653);
                                        long jA0w = threadKey.A0w();
                                        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c52742Wq, 0);
                                        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                                        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, C35681Gye.A00(c52742Wq, mailboxFutureImplA04, 8, jA0w), false);
                                        mailboxFutureImplA04.addResultCallback(new C30259EFm(4, c273418wA02, mutableLiveDataA0A, c273418wA022, threadKey, c273418wA0F));
                                        C273418w.A0E(c34213GCu2.A02).execute(new HE4(fbUserSession2, c34213GCu2, AbstractC93734aB.A0y(threadKey)));
                                        mutableLiveDataA0A.observeForever(new C34559GbW(mutableLiveDataA0A, deleteThreadDialogFragment, 6));
                                        return;
                                    }
                                }
                                str = "fbUserSession";
                            }
                            str = "dialogBasedProgressIndicator";
                        }
                    }
                }
                str = "threadKeys";
            } else if (deleteThreadDialogFragment.A0E) {
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
    }

    public static final void A08(DeleteThreadDialogFragment deleteThreadDialogFragment) {
        String str;
        InterfaceC36376HQb interfaceC36376HQb = deleteThreadDialogFragment.A05;
        if (interfaceC36376HQb != null) {
            interfaceC36376HQb.Bzu();
        }
        Context context = deleteThreadDialogFragment.A0F;
        if (context != null) {
            ImmutableList immutableList = deleteThreadDialogFragment.A08;
            if (immutableList == null) {
                str = "threadKeys";
            } else if (!(immutableList instanceof Collection) || !immutableList.isEmpty()) {
                Iterator<E> it = immutableList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (AbstractC22357AkI.A0P(deleteThreadDialogFragment.A0G).A1T(C18O.A0g(ECF.A0m(it)))) {
                            GJZ gjz = GJZ.A00;
                            if (deleteThreadDialogFragment.A00 == null) {
                                str = "fbUserSession";
                            } else {
                                gjz.A00(context, "1746996535850441", null);
                            }
                        }
                    }
                }
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
        try {
            C0X0 childFragmentManager = deleteThreadDialogFragment.getChildFragmentManager();
            if (childFragmentManager == null || !C0A8.A01(childFragmentManager)) {
                return;
            }
            deleteThreadDialogFragment.A0z();
        } catch (IllegalStateException e) {
            C18960nH.A0Q("DeleteThreadDialogFragment", e, "exception when getting childFragmentManager before dismissing deletion dialog");
        }
    }

    @Override // p000X.C09Z, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        InterfaceC36376HQb interfaceC36376HQb = this.A05;
        if (interfaceC36376HQb != null) {
            interfaceC36376HQb.Bzi();
        }
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0088 A[PHI: r10
      0x0088: PHI (r10v1 java.lang.String) = 
      (r10v0 java.lang.String)
      (r10v0 java.lang.String)
      (r10v0 java.lang.String)
      (r10v0 java.lang.String)
      (r10v2 java.lang.String)
     binds: [B:6:0x0069, B:8:0x007c, B:18:0x00cb, B:52:0x017a, B:11:0x0086] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01d3  */
    @Override // com.facebook.messaging.dialog.ConfirmActionDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onCreate(Bundle bundle) {
        String str;
        G5D g5d;
        String strA03;
        int iA02 = C0DX.A02(495192304);
        this.A00 = C18P.A0L(this);
        super.onCreate(bundle);
        Bundle bundleRequireArguments = requireArguments();
        Iterable iterable = (Iterable) bundleRequireArguments.getSerializable("thread_keys");
        this.A08 = iterable != null ? C1C4.A02(ImmutableList.builder(), iterable) : ImmutableList.m410of();
        this.A0D = bundleRequireArguments.getBoolean("allow_partial_success", false);
        this.A0C = bundleRequireArguments.getBoolean("should_show_delete_more", false);
        this.A0E = bundleRequireArguments.getBoolean("delete_for_channel", false);
        this.A09 = bundleRequireArguments.getString("community_id");
        this.A0B = bundleRequireArguments.getString("group_id");
        this.A0A = bundleRequireArguments.getString("entry_point");
        this.A03 = C27791Ba.A01(this, 49309);
        FbUserSession fbUserSession = this.A00;
        String str2 = "fbUserSession";
        if (fbUserSession != null) {
            this.A04 = AbstractC29061Hl.A02(fbUserSession, 66406);
            C4MP c4mp = (C4MP) AbstractC272018e.A05(115489);
            FbUserSession fbUserSession2 = this.A00;
            if (fbUserSession2 != null) {
                Context contextRequireContext = requireContext();
                ImmutableList immutableList = this.A08;
                if (immutableList == null) {
                    str2 = "threadKeys";
                } else {
                    AbstractC272018e.A0F(c4mp);
                    try {
                        C32939FfX c32939FfX = new C32939FfX();
                        c32939FfX.A01 = fbUserSession2;
                        c32939FfX.A00 = contextRequireContext;
                        c32939FfX.A06 = immutableList;
                        c32939FfX.A04 = C273318u.A00(67131);
                        c32939FfX.A03 = C273318u.A00(67969);
                        c32939FfX.A02 = C273318u.A01(contextRequireContext, 65696);
                        c32939FfX.A05 = C273318u.A00(147551);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        AbstractC272018e.A0D();
                        this.A07 = c32939FfX;
                        FbUserSession fbUserSession3 = this.A00;
                        if (fbUserSession3 != null) {
                            boolean zA00 = c32939FfX.A00(fbUserSession3);
                            Bundle bundleRequireArguments2 = requireArguments();
                            if (this.A00 != null) {
                                boolean zA1X = C18N.A1X(C1CO.A08(), 36311251248286673L);
                                ImmutableList immutableList2 = this.A08;
                                str = "threadKeys";
                                if (immutableList2 == null) {
                                    C24750yX.A0O(str);
                                } else if (immutableList2.isEmpty()) {
                                    String string = bundleRequireArguments2.getString("dialog_title", AbstractC22354AkF.A0x(this, zA1X ? 2132035562 : 2132034137));
                                    if (!zA00) {
                                        C32939FfX c32939FfX2 = this.A07;
                                        if (c32939FfX2 == null) {
                                            str = "reportThreadHelper";
                                            C24750yX.A0O(str);
                                        } else {
                                            FbUserSession fbUserSession4 = this.A00;
                                            if (fbUserSession4 != null) {
                                                ImmutableList immutableList3 = c32939FfX2.A06;
                                                if (immutableList3.size() == 1) {
                                                    User userA00 = ((C48332Ba) C1C7.A05(fbUserSession4, 65744)).A00(AbstractC93744aC.A0P(((ThreadKey) immutableList3.get(0)).A02));
                                                    if (userA00 != null) {
                                                        Name name = userA00.A0a;
                                                        if (name.displayName != null) {
                                                            strA03 = name.A03();
                                                            C24750yX.A0C(strA03);
                                                        }
                                                        String string2 = getString(2132034141, strA03, getString(2132022450));
                                                        C24750yX.A0C(string2);
                                                        String string3 = bundleRequireArguments2.getString("dialog_message", string2);
                                                        if (this.A00 == null) {
                                                            String string4 = bundleRequireArguments2.getString("confirm_text", AbstractC22354AkF.A0x(this, ECJ.A1K() ? 2132035561 : 2132021600));
                                                            g5d = new G5D(string, getString(2132021593));
                                                            g5d.A03 = string3;
                                                            g5d.A02 = getString(2132034139);
                                                            g5d.A04 = string4;
                                                            ECF.A1S(this, g5d);
                                                            this.A02 = ((GDQ) AbstractC165617oR.A0l(this, 82473)).A01(requireContext(), 2132034140);
                                                            C0DX.A08(-464541841, iA02);
                                                            return;
                                                        }
                                                        C18N.A1A();
                                                    }
                                                }
                                                strA03 = "";
                                                String string22 = getString(2132034141, strA03, getString(2132022450));
                                                C24750yX.A0C(string22);
                                                String string32 = bundleRequireArguments2.getString("dialog_message", string22);
                                                if (this.A00 == null) {
                                                }
                                            }
                                            str = "fbUserSession";
                                            C24750yX.A0O(str);
                                        }
                                    } else if (this.A00 != null) {
                                        String string5 = bundleRequireArguments2.getString("dialog_message", C1CO.A0C(36311251248286673L) ? AbstractC22354AkF.A0x(this, 2132035560) : "");
                                        String string6 = bundleRequireArguments2.getString("neutral_text");
                                        if (this.A00 != null) {
                                            g5d = new G5D(string, bundleRequireArguments2.getString("confirm_text", AbstractC22354AkF.A0x(this, ECJ.A1K() ? 2132035561 : 2132021600)));
                                            g5d.A03 = string5;
                                            String string7 = getString(2132021593);
                                            if (string6 != null) {
                                                g5d.A04 = string7;
                                                g5d.A02 = string6;
                                            } else {
                                                g5d.A02 = string7;
                                            }
                                            ECF.A1S(this, g5d);
                                            this.A02 = ((GDQ) AbstractC165617oR.A0l(this, 82473)).A01(requireContext(), 2132034140);
                                            C0DX.A08(-464541841, iA02);
                                            return;
                                        }
                                        C18N.A1A();
                                    }
                                } else {
                                    ImmutableList immutableList4 = this.A08;
                                    if (immutableList4 != null) {
                                        immutableList4.get(0);
                                        String string8 = bundleRequireArguments2.getString("dialog_title", AbstractC22354AkF.A0x(this, zA1X ? 2132035562 : 2132034137));
                                        if (!zA00) {
                                        }
                                    }
                                    C24750yX.A0O(str);
                                }
                            } else {
                                str = "fbUserSession";
                                C24750yX.A0O(str);
                            }
                        }
                    } catch (Throwable th) {
                        AbstractC272018e.A0D();
                        throw th;
                    }
                }
                C24750yX.A0O(str2);
            } else {
                C24750yX.A0O(str2);
            }
        }
        throw C0RU.createAndThrow();
    }
}
