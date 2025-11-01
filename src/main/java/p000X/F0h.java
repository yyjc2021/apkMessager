package p000X;

import android.content.Context;
import android.text.Layout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.integrity.frx.model.FRXParams;
import com.facebook.messaging.integrity.frx.selectmessages.SelectMessagesFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class F0h extends EDI {
    public C1Ae A00;
    public FRXParams A01;
    public C32881Fdv A02;
    public C209109wp A03;
    public FhA A04;
    public C34122G7y A05;
    public ThreadSummary A06;
    public String A07;
    public String A08;
    public List A09;
    public boolean A0A;
    public boolean A0B;

    public static final void A00(F0h f0h) {
        String str;
        if (((EDI) f0h).A00 != null) {
            SelectMessagesFragment selectMessagesFragment = (SelectMessagesFragment) f0h.A04();
            LithoView lithoView = selectMessagesFragment.A02;
            if (lithoView == null) {
                str = "lithoView";
            } else {
                C209189wx c209189wx = selectMessagesFragment.A04;
                if (c209189wx != null) {
                    BZ3 bz3A05 = C25470Bx8.A05(c209189wx.A01.A01);
                    bz3A05.A2P(2132032777);
                    C25470Bx8 c25470Bx8 = bz3A05.A01;
                    c25470Bx8.A04 = false;
                    c25470Bx8.A03 = null;
                    c25470Bx8.A01 = Layout.Alignment.ALIGN_NORMAL;
                    bz3A05.A01.A00 = SelectMessagesFragment.A06(selectMessagesFragment).B7S();
                    C25470Bx8 c25470Bx8A2N = bz3A05.A2N();
                    C24750yX.A0C(c25470Bx8A2N);
                    lithoView.A10(c25470Bx8A2N);
                    return;
                }
                str = "listComponentManager";
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
    }

    public static final void A01(F0h f0h, boolean z) {
        C34089G4f c34089G4f;
        String str;
        int iA01;
        Capabilities capabilitiesA02;
        if (((EDI) f0h).A00 != null) {
            FhA fhA = f0h.A04;
            if (fhA != null) {
                c34089G4f = new C34089G4f();
                c34089G4f.A04 = AnonymousClass001.A0x();
                c34089G4f.A03 = fhA.A03;
                c34089G4f.A05 = fhA.A05;
                c34089G4f.A00 = fhA.A00;
                c34089G4f.A02 = fhA.A02;
                c34089G4f.A01 = fhA.A01;
                c34089G4f.A04 = C18N.A0y(fhA.A04);
            } else {
                C209109wp c209109wp = f0h.A03;
                if (c209109wp == null) {
                    throw AnonymousClass001.A0O();
                }
                c34089G4f = new C34089G4f();
                c34089G4f.A00 = c209109wp;
                c34089G4f.A01 = f0h.A06;
            }
            if (f0h.A0B) {
                c34089G4f.A03 = Integer.valueOf(f0h.A0A ? 2132026244 : 2132032793);
                if (!c34089G4f.A04.contains("bottomButtonResId")) {
                    HashSet hashSetA0y = C18N.A0y(c34089G4f.A04);
                    c34089G4f.A04 = hashSetA0y;
                    hashSetA0y.add("bottomButtonResId");
                }
                c34089G4f.A05 = f0h.A0A;
            }
            c34089G4f.A02 = C18N.A0d(f0h.A09);
            FhA fhA2 = new FhA();
            fhA2.A03 = c34089G4f.A03;
            fhA2.A05 = c34089G4f.A05;
            fhA2.A06 = z;
            C209109wp c209109wp2 = c34089G4f.A00;
            C2N6.A07(c209109wp2, "rowItemCollection");
            fhA2.A00 = c209109wp2;
            ImmutableList immutableList = c34089G4f.A02;
            C2N6.A07(immutableList, "selectedMessages");
            fhA2.A02 = immutableList;
            fhA2.A01 = c34089G4f.A01;
            fhA2.A04 = Collections.unmodifiableSet(c34089G4f.A04);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            f0h.A04 = fhA2;
            SelectMessagesFragment selectMessagesFragment = (SelectMessagesFragment) f0h.A04();
            LithoView lithoView = selectMessagesFragment.A02;
            if (lithoView != null) {
                G0K g0k = selectMessagesFragment.A06;
                str = "stateStore";
                if (g0k != null) {
                    Class cls = Boolean.TYPE;
                    C24750yX.A0G(cls, 1);
                    Object obj = g0k.A00.get("key_is_banner_visible");
                    if (obj == null || !cls.isInstance(obj)) {
                        obj = true;
                    }
                    boolean zA1U = AnonymousClass001.A1U(obj);
                    if (fhA2.A06) {
                        G0K g0k2 = selectMessagesFragment.A06;
                        if (g0k2 != null) {
                            Class cls2 = Integer.TYPE;
                            C209109wp c209109wp3 = fhA2.A00;
                            FbUserSession fbUserSession = selectMessagesFragment.A00;
                            if (fbUserSession != null) {
                                Context contextRequireContext = selectMessagesFragment.requireContext();
                                ImmutableList immutableListA00 = c209109wp3.A00;
                                if (immutableListA00 == null) {
                                    immutableListA00 = c209109wp3.A00(contextRequireContext, fbUserSession);
                                }
                                Integer numValueOf = Integer.valueOf(immutableListA00.size() - 1);
                                C24750yX.A0G(cls2, 1);
                                Object obj2 = g0k2.A00.get("key_last_visible_item_position");
                                if (obj2 == null || !cls2.isInstance(obj2)) {
                                    obj2 = numValueOf;
                                }
                                iA01 = AnonymousClass001.A01(obj2);
                            }
                            C24750yX.A0O("fbUserSession");
                        }
                    } else {
                        iA01 = -1;
                    }
                    ThreadSummary threadSummary = fhA2.A01;
                    if (threadSummary != null) {
                        C273418w c273418w = selectMessagesFragment.A01;
                        if (c273418w == null) {
                            str = "threadCapabilityFactory";
                        } else {
                            C5TE c5te = (C5TE) C273418w.A0D(c273418w);
                            Context contextRequireContext2 = selectMessagesFragment.requireContext();
                            FbUserSession fbUserSession2 = selectMessagesFragment.A00;
                            if (fbUserSession2 != null) {
                                capabilitiesA02 = c5te.A02(contextRequireContext2, fbUserSession2, threadSummary, null, null);
                            }
                            C24750yX.A0O("fbUserSession");
                        }
                    } else {
                        capabilitiesA02 = C5TE.A06;
                    }
                    C209189wx c209189wx = selectMessagesFragment.A04;
                    if (c209189wx == null) {
                        str = "listComponentManager";
                    } else {
                        MigColorScheme migColorSchemeA06 = SelectMessagesFragment.A06(selectMessagesFragment);
                        FbUserSession fbUserSession3 = selectMessagesFragment.A00;
                        if (fbUserSession3 != null) {
                            C33782Fvd c33782Fvd = selectMessagesFragment.A08;
                            G0K g0k3 = selectMessagesFragment.A06;
                            if (g0k3 != null) {
                                C0X0 parentFragmentManager = selectMessagesFragment.getParentFragmentManager();
                                C0X0 c0x0A0C = AbstractC22355AkG.A0C(selectMessagesFragment);
                                AbstractC165617oR.A1V(c33782Fvd, 1, capabilitiesA02);
                                C31947EwD c31947EwD = new C31947EwD();
                                c31947EwD.A04 = c33782Fvd;
                                c31947EwD.A06 = fhA2;
                                c31947EwD.A07 = g0k3;
                                c31947EwD.A0A = zA1U;
                                c31947EwD.A00 = iA01;
                                c31947EwD.A05 = c209189wx;
                                c31947EwD.A08 = migColorSchemeA06;
                                c31947EwD.A03 = fbUserSession3;
                                c31947EwD.A02 = parentFragmentManager;
                                c31947EwD.A01 = c0x0A0C;
                                c31947EwD.A09 = capabilitiesA02;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                lithoView.A10(c31947EwD);
                                return;
                            }
                        }
                        C24750yX.A0O("fbUserSession");
                    }
                }
                throw C0RU.createAndThrow();
            }
            str = "lithoView";
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
    }

    public void A06(FbUserSession fbUserSession) {
        if (super.A00 != null) {
            AbstractC22352AkD.A1Q(A04());
        }
        FRXParams fRXParams = this.A01;
        if (fRXParams != null) {
            C135286Vy c135286Vy = (C135286Vy) AbstractC93744aC.A0f(this.A00, 83189);
            ThreadKey threadKey = fRXParams.A04;
            EnumC113335Tj enumC113335Tj = fRXParams.A00;
            C24750yX.A0C(enumC113335Tj);
            String str = this.A07;
            long size = this.A09.size();
            EnumC113315Th enumC113315Th = fRXParams.A09;
            C24750yX.A0C(enumC113315Th);
            C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "frx_messenger_feedback_select_messages_closed");
            if (!c62112rgA0A.isSampled() || threadKey == null) {
                return;
            }
            C135286Vy.A01(c62112rgA0A, fbUserSession, c135286Vy);
            c62112rgA0A.A6X("selected_message_count", Long.valueOf(size));
            AbstractC34432GRn.A03(c62112rgA0A, fbUserSession, enumC113335Tj, threadKey);
            C135286Vy.A03(c62112rgA0A, fbUserSession, threadKey, enumC113315Th, str);
        }
    }
}
