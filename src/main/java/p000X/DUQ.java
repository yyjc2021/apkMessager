package p000X;

import android.content.Context;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.note.p096ui.consumption.reactions.NotesReactionsManager;
import com.google.common.collect.ImmutableList;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;

/* loaded from: classes6.dex */
public final class DUQ implements EB0 {
    public final /* synthetic */ B55 A00;

    public DUQ(B55 b55) {
        this.A00 = b55;
    }

    @Override // p000X.EB0
    public void AGU() {
        B55.A06(this.A00);
    }

    @Override // p000X.EB0
    public void ByS(String str) {
        String str2;
        B55 b55 = this.A00;
        C27507CwN c27507CwN = b55.A0D;
        if (c27507CwN == null) {
            str2 = "notesMusicPlayerController";
        } else {
            c27507CwN.A00(str);
            B55.A07(b55);
            B55.A06(b55);
            AbstractC272018e.A05(83226);
            EnumC81683qh enumC81683qh = EnumC81683qh.RESHARE;
            BS3 bs3 = b55.A0C;
            if (bs3 == null) {
                str2 = "consumptionViewDataModel";
            } else {
                EnumC131656Hr enumC131656Hr = bs3.A0A ? EnumC131656Hr.A03 : EnumC131656Hr.A0Q;
                EnumC81693qi enumC81693qi = EnumC81693qi.A1W;
                Note note = b55.A0A;
                if (note != null) {
                    D15.A00(b55, enumC81693qi, enumC131656Hr, enumC81683qh, note, C29685Dwe.A01(b55, 1), C29685Dwe.A01(b55, 2), false);
                    return;
                }
                str2 = "note";
            }
        }
        C24750yX.A0O(str2);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.EB0
    public void C85(int i) {
        String str;
        String str2;
        Function0 function0;
        B55 b55 = this.A00;
        C27770D3f c27770D3f = b55.A0E;
        if (c27770D3f != null && (function0 = c27770D3f.A08) != null) {
            function0.invoke();
        }
        if (b55.A0N) {
            B55.A06(b55);
        } else {
            b55.A0N = true;
            LithoView lithoView = b55.A07;
            if (lithoView != null) {
                lithoView.clearFocus();
            }
            B55.A05(b55);
            C27607CyU c27607CyU = b55.A0F;
            if (c27607CyU == null) {
                str = "consumptionViewController";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            }
            c27607CyU.A02(32);
            int dimensionPixelSize = i + AbstractC93744aC.A05(b55).getDimensionPixelSize(C01882._name_removed__res_0x7f19005a);
            LinearLayout linearLayout = b55.A04;
            if (linearLayout != null) {
                linearLayout.setPadding(0, 0, 0, dimensionPixelSize);
            }
            FrameLayout frameLayout = b55.A03;
            if (frameLayout != null) {
                frameLayout.setVisibility(0);
            }
            if (b55.A0P && b55.A00 == AbstractC26555Cfd.A00(C0RG.A01)) {
                b55.A0P = false;
                B55.A07(b55);
            }
        }
        C81433qH c81433qH = b55.A0B;
        if (c81433qH != null) {
            BS3 bs3 = b55.A0C;
            str = "consumptionViewDataModel";
            if (bs3 != null) {
                EnumC131656Hr enumC131656Hr = bs3.A02;
                EnumC56827SXp enumC56827SXp = bs3.A03;
                boolean z = bs3.A0A;
                Note note = b55.A0A;
                str2 = "note";
                if (note != null) {
                    long j = note.A05;
                    long jA00 = BS3.A00(bs3);
                    Note note2 = b55.A0A;
                    if (note2 != null) {
                        long j2 = note2.A07;
                        C2KO c2ko = C2KO.A05;
                        C2KS c2ks = C2KS.A06;
                        EnumC81693qi enumC81693qi = EnumC81693qi.A0T;
                        BS3 bs32 = b55.A0C;
                        if (bs32 != null) {
                            c81433qH.A0E(enumC81693qi, enumC131656Hr, c2ko, enumC56827SXp, c2ks, bs32.A01(), bs32.A00, j, jA00, j2, z, bs32.A09, false);
                            return;
                        }
                    }
                }
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
        str2 = "notesLogger";
        C24750yX.A0O(str2);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.EB0
    public void CNw(View view, BRQ brq, String str) throws JSONException, NumberFormatException {
        C24750yX.A0G(brq, 2);
        B55 b55 = this.A00;
        Context context = b55.A01;
        String str2 = "context";
        if (context == null) {
            C24750yX.A0O(str2);
        } else {
            FbUserSession fbUserSession = b55.A05;
            if (fbUserSession == null) {
                str2 = "fbUserSession";
            } else {
                Note note = b55.A0A;
                if (note == null) {
                    C24750yX.A0O("note");
                } else {
                    boolean zA00 = note.A0F.A00(0);
                    String strValueOf = String.valueOf(note.A05);
                    NotesReactionsManager notesReactionsManagerA1F = AbstractC22355AkG.A0H(602).A1F(context, fbUserSession);
                    if (strValueOf != null) {
                        if (zA00) {
                            notesReactionsManagerA1F.A01(str, strValueOf);
                            ((C81433qH) C1C7.A02(null, fbUserSession, 83211)).A0I(null, 14);
                            C145146q2 c145146q2 = (C145146q2) C1C7.A02(null, fbUserSession, 67411);
                            ThreadKey threadKey = brq.A03;
                            if (threadKey != null) {
                                C2KN c2knA05 = AbstractC22354AkF.A05(brq.A09 ? 1 : 0);
                                NavigationTrigger navigationTrigger = brq.A04;
                                c145146q2.A03(brq.A01, c2knA05, threadKey, (ThreadSummary) brq.A07.getValue(), navigationTrigger, null, 14);
                            }
                        } else {
                            ThreadKey threadKey2 = brq.A03;
                            if (threadKey2 != null) {
                                AbstractC272018e.A05(68991);
                                DWu dWuA00 = DWu.A00(context, threadKey2, brq.A04, new DWr(context, note, null, brq, null, null, "notes_consumption", true), ImmutableList.m411of((Object) new C149926yW(fbUserSession, context)));
                                String strA0j = AbstractC93744aC.A0j();
                                C113905Vz c113905Vz = new C113905Vz();
                                c113905Vz.A03("");
                                c113905Vz.A02 = str;
                                c113905Vz.A0A = strA0j;
                                DWu.A02(fbUserSession, dWuA00, new C5W2(c113905Vz), AbstractC147366u7.A00(C0RG.A00));
                            }
                        }
                    }
                    if (b55.A0F == null) {
                        str2 = "consumptionViewController";
                    } else {
                        BS3 bs3 = b55.A0C;
                        if (bs3 != null) {
                            C27607CyU.A00(view, b55.A08, bs3, str);
                            if (zA00) {
                                AbstractC272018e.A05(83299);
                                Context context2 = b55.A01;
                                if (context2 != null) {
                                    D16.A00(context2, C18N.A0t(context2, 2132031395));
                                }
                            }
                            B55.A04(EnumC25957CLd.A04, b55);
                            return;
                        }
                        str2 = "consumptionViewDataModel";
                    }
                }
            }
            C24750yX.A0O(str2);
        }
        throw C0RU.createAndThrow();
    }

    @Override // p000X.EB0
    public void CPO(int i) {
        B55 b55;
        View view;
        if ((i == 17 || i == 18) && (view = (b55 = this.A00).mView) != null) {
            InputMethodManager inputMethodManager = b55.A02;
            if (inputMethodManager == null) {
                C24750yX.A0O("inputMethodManager");
                throw C0RU.createAndThrow();
            }
            AbstractC22359AkK.A1A(view, inputMethodManager);
        }
        B55.A04(EnumC25957CLd.A05, this.A00);
    }

    @Override // p000X.EB0
    public void CZN() {
        Function0 function0;
        C27770D3f c27770D3f = this.A00.A0E;
        if (c27770D3f == null || !c27770D3f.A0C || (function0 = c27770D3f.A09) == null) {
            return;
        }
        function0.invoke();
    }

    @Override // p000X.EB0
    public void CZO() {
        Function0 function0;
        B55 b55 = this.A00;
        LithoView lithoView = b55.A07;
        if (lithoView != null) {
            lithoView.A0c(true);
            lithoView.A05 = true;
            lithoView.requestLayout();
        }
        C27186CqH c27186CqH = (C27186CqH) b55.A0Y.getValue();
        if (c27186CqH != null && C18O.A1Y(c27186CqH.A01, true)) {
            c27186CqH.A01 = C18N.A0g();
        }
        C27770D3f c27770D3f = b55.A0E;
        if (c27770D3f == null || !c27770D3f.A0C || (function0 = c27770D3f.A08) == null) {
            return;
        }
        function0.invoke();
    }

    @Override // p000X.EB0
    public void CZP() {
        B55 b55 = this.A00;
        if (b55.A0N) {
            B55.A06(b55);
        }
        if (b55.A0P && b55.A00 == AbstractC26555Cfd.A00(C0RG.A01)) {
            b55.A0P = false;
            B55.A07(b55);
        }
    }
}
