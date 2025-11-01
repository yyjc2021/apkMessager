package p000X;

import androidx.lifecycle.ViewModelKt;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels.AiBotCreationViewModel;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Dwt */
/* loaded from: classes6.dex */
public final class C29700Dwt extends C0RQ implements Function1 {
    public final /* synthetic */ boolean $isEnabled;
    public final /* synthetic */ String $type;
    public final /* synthetic */ C24937Bnq this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29700Dwt(C24937Bnq c24937Bnq, String str, boolean z) {
        super(1);
        this.this$0 = c24937Bnq;
        this.$type = str;
        this.$isEnabled = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0073  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        String str;
        int iHashCode;
        C56332fO c56332fOA08;
        String str2;
        C0WC c0wc;
        C22456Alw c22456AlwA0Y;
        BSk bSk;
        BSk bSk2;
        Object value;
        C22456Alw c22456Alw;
        C22456Alw c22456AlwA0Y2;
        String str3;
        C0WC c0wc2;
        C22456Alw c22456AlwA0Y3;
        AbstractC27651CzM abstractC27651CzM = this.this$0.A02;
        String str4 = this.$type;
        boolean z = !this.$isEnabled;
        C0C c0c = (C0C) abstractC27651CzM;
        C24750yX.A0G(str4, 0);
        AiBotCreationViewModel aiBotCreationViewModel = c0c.A0A;
        String str5 = null;
        if (aiBotCreationViewModel == null || (c0wc2 = aiBotCreationViewModel.A0G) == null || (c22456AlwA0Y3 = AbstractC22353AkE.A0Y(c0wc2)) == null) {
            str = null;
            if (aiBotCreationViewModel != null) {
            }
            iHashCode = str4.hashCode();
            if (iHashCode == -1930792634) {
                if (iHashCode != -1051626943) {
                    if (iHashCode == -384252950 && str4.equals("FIRST_COMMENTS_ON_SELF_OWNED_POSTS")) {
                        c56332fOA08 = AbstractC27651CzM.A08(c0c);
                        if (C0JZ.A00(c56332fOA08)) {
                            str2 = "settings_ai_comments_first_comments_on_self_owned_posts_clicked";
                            c56332fOA08.A0B("persona_id", AbstractC22361AkM.A0k(c56332fOA08, str2, str));
                            c56332fOA08.A0C("session_id", str5);
                            c56332fOA08.Beo();
                        }
                    }
                } else if (str4.equals("REPLIED_COMMENTS_ON_SELF_OWNED_POSTS")) {
                    c56332fOA08 = AbstractC27651CzM.A08(c0c);
                    if (C0JZ.A00(c56332fOA08)) {
                        str2 = "settings_ai_comments_replied_comments_on_self_owned_posts_clicked";
                        c56332fOA08.A0B("persona_id", AbstractC22361AkM.A0k(c56332fOA08, str2, str));
                        c56332fOA08.A0C("session_id", str5);
                        c56332fOA08.Beo();
                    }
                }
            } else if (str4.equals("REPLIED_COMMENTS_ON_OTHER_AI_POSTS")) {
                c56332fOA08 = AbstractC27651CzM.A08(c0c);
                if (C0JZ.A00(c56332fOA08)) {
                    str2 = "settings_ai_comments_replied_comments_on_other_ai_posts_clicked";
                    c56332fOA08.A0B("persona_id", AbstractC22361AkM.A0k(c56332fOA08, str2, str));
                    c56332fOA08.A0C("session_id", str5);
                    c56332fOA08.Beo();
                }
            }
            if (aiBotCreationViewModel != null && (c22456AlwA0Y = AbstractC22353AkE.A0Y((c0wc = aiBotCreationViewModel.A0G))) != null && (bSk = c22456AlwA0Y.A01) != null) {
                bSk2 = new BSk(1, !str4.equals("FIRST_COMMENTS_ON_SELF_OWNED_POSTS") ? z : bSk.A00, !str4.equals("REPLIED_COMMENTS_ON_SELF_OWNED_POSTS") ? z : bSk.A02, !str4.equals("REPLIED_COMMENTS_ON_OTHER_AI_POSTS") ? z : bSk.A01);
                do {
                    value = c0wc.getValue();
                    c22456Alw = (C22456Alw) value;
                } while (!c0wc.AH4(value, c22456Alw == null ? C22456Alw.A00(null, bSk2, null, null, null, null, c22456Alw, null, null, null, null, null, null, null, null, null, null, -1, 0, false, false, false, false, false, false, false) : null));
                c22456AlwA0Y2 = AbstractC22353AkE.A0Y(c0wc);
                if (c22456AlwA0Y2 != null && (str3 = c22456AlwA0Y2.A0G) != null) {
                    AbstractC42681u7.A02(null, null, new C29027Dlp(aiBotCreationViewModel, str3, str4, (InterfaceC09350Kg) null, 3, z), ViewModelKt.getViewModelScope(aiBotCreationViewModel), 3);
                }
            }
            return C0Es.A00;
        }
        str = c22456AlwA0Y3.A0G;
        str5 = aiBotCreationViewModel.A0B;
        iHashCode = str4.hashCode();
        if (iHashCode == -1930792634) {
        }
        if (aiBotCreationViewModel != null) {
            bSk2 = new BSk(1, !str4.equals("FIRST_COMMENTS_ON_SELF_OWNED_POSTS") ? z : bSk.A00, !str4.equals("REPLIED_COMMENTS_ON_SELF_OWNED_POSTS") ? z : bSk.A02, !str4.equals("REPLIED_COMMENTS_ON_OTHER_AI_POSTS") ? z : bSk.A01);
            do {
                value = c0wc.getValue();
                c22456Alw = (C22456Alw) value;
            } while (!c0wc.AH4(value, c22456Alw == null ? C22456Alw.A00(null, bSk2, null, null, null, null, c22456Alw, null, null, null, null, null, null, null, null, null, null, -1, 0, false, false, false, false, false, false, false) : null));
            c22456AlwA0Y2 = AbstractC22353AkE.A0Y(c0wc);
            if (c22456AlwA0Y2 != null) {
                AbstractC42681u7.A02(null, null, new C29027Dlp(aiBotCreationViewModel, str3, str4, (InterfaceC09350Kg) null, 3, z), ViewModelKt.getViewModelScope(aiBotCreationViewModel), 3);
            }
        }
        return C0Es.A00;
    }
}
