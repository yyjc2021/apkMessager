package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.bloks.messenger.launcher.MSGBloksBottomSheetBehavior;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01903;
import java.util.Set;

/* loaded from: classes5.dex */
public final class A7u implements View.OnClickListener {

    /* renamed from: $t */
    public final int f732$t;
    public final Object A00;
    public final Object A01;
    public final String A02;

    public A7u(Object obj, Object obj2, String str, int i) {
        this.f732$t = i;
        this.A01 = obj;
        this.A00 = obj2;
        this.A02 = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007c  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        int iA05;
        int i;
        String str;
        Context contextRequireContext;
        EnumC41571rt enumC41571rt;
        View view2;
        C206069q1 c206069q1;
        Resources resources;
        int i2;
        Context context;
        switch (this.f732$t) {
            case 0:
                iA05 = C0DX.A05(-200064648);
                Context context2 = (Context) this.A00;
                FbUserSession fbUserSession = (FbUserSession) this.A01;
                String str2 = this.A02;
                if (C0A0.A00(context2) != null) {
                    AbstractC26249CaK.A00(context2, fbUserSession, null, str2, null);
                }
                i = 684579855;
                break;
            case 1:
                iA05 = C0DX.A05(-346484971);
                Context context3 = (Context) this.A01;
                String str3 = this.A02;
                C44827L7j c44827L7jA06 = AbstractC76803hP.A06();
                N3I n3iA0D = AbstractC165607oQ.A0D("com.bloks.www.p2m.review");
                n3iA0D.A02("order_id", str3);
                AbstractC165607oQ.A1F(context3, c44827L7jA06, n3iA0D);
                i = -2002081417;
                break;
            case 2:
                iA05 = C0DX.A05(-2043328189);
                C187228rQ c187228rQA0c = AbstractC165627oS.A0c();
                BaseMigBottomSheetDialogFragment baseMigBottomSheetDialogFragment = (BaseMigBottomSheetDialogFragment) this.A01;
                CHG chg = MigBottomSheetDialogFragment.A00;
                c187228rQA0c.A02((Context) this.A00, AbstractC93734aB.A0G(this.A02), baseMigBottomSheetDialogFragment.fbUserSession);
                i = 1258123069;
                break;
            case 3:
                iA05 = C0DX.A05(-1867576840);
                Context context4 = (Context) this.A01;
                C0X0 c0x0 = (C0X0) this.A00;
                String str4 = this.A02;
                C44827L7j c44827L7jA062 = AbstractC76803hP.A06();
                N3I n3iA0D2 = AbstractC165607oQ.A0D("com.bloks.www.messagingoffers.details");
                n3iA0D2.A02("offer_id", str4);
                n3iA0D2.A02("referrer", C24750yX.A04("MESSAGING_OFFER_REMINDER_XMAT"));
                c44827L7jA062.A0A(context4, c0x0, new MSGBloksBottomSheetBehavior(true, true, true), null, n3iA0D2.A00(), 40, 75);
                i = 387680758;
                break;
            case 4:
                iA05 = C0DX.A05(345678589);
                C193599Br c193599Br = (C193599Br) this.A01;
                Set set = c193599Br.A0A;
                String str5 = this.A02;
                boolean zContains = set.contains(str5);
                TextView textView = (TextView) this.A00;
                if (!zContains) {
                    set.add(str5);
                    Context context5 = c193599Br.A01;
                    str = "darkTheme";
                    if (context5 != null) {
                        Resources resources2 = context5.getResources();
                        Context context6 = c193599Br.A01;
                        if (context6 != null) {
                            textView.setBackground(resources2.getDrawable(C01903.survey_option_button_background_selected, context6.getTheme()));
                            contextRequireContext = c193599Br.requireContext();
                            enumC41571rt = EnumC41571rt.A04;
                            textView.setTextColor(C41601rw.A02.A03(contextRequireContext, enumC41571rt));
                            view2 = c193599Br.A02;
                            if (view2 != null) {
                            }
                            c206069q1 = c193599Br.A03;
                            if (c206069q1 != null) {
                            }
                            i = -732755451;
                        }
                    }
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                set.remove(str5);
                Context context7 = c193599Br.A01;
                str = "darkTheme";
                if (context7 != null) {
                    Resources resources3 = context7.getResources();
                    Context context8 = c193599Br.A01;
                    if (context8 != null) {
                        textView.setBackground(resources3.getDrawable(C01903.options_button_background, context8.getTheme()));
                        contextRequireContext = c193599Br.requireContext();
                        enumC41571rt = EnumC41571rt.A07;
                        textView.setTextColor(C41601rw.A02.A03(contextRequireContext, enumC41571rt));
                        view2 = c193599Br.A02;
                        if (view2 != null) {
                            View viewFindViewById = view2.findViewById(R.id._name_removed__res_0x7f0b143e);
                            boolean zIsEmpty = set.isEmpty();
                            Context context9 = c193599Br.A01;
                            if (zIsEmpty) {
                                if (context9 != null) {
                                    resources = context9.getResources();
                                    i2 = C01903.send_feedback_button_background;
                                    context = c193599Br.A01;
                                    if (context != null) {
                                        viewFindViewById.setBackground(resources.getDrawable(i2, context.getTheme()));
                                    }
                                }
                            } else if (context9 != null) {
                                resources = context9.getResources();
                                i2 = C01903.send_feedback_button_selected;
                                context = c193599Br.A01;
                                if (context != null) {
                                }
                            }
                        }
                        c206069q1 = c193599Br.A03;
                        if (c206069q1 != null) {
                            C8G2.A05(c206069q1.A00, 300000L);
                        }
                        i = -732755451;
                        break;
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            default:
                return;
        }
        C0DX.A0B(i, iA05);
    }
}
