package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.style.StyleSpan;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.confirmation.ConfirmationConfigurationComponentRowView;
import com.facebook.payments.confirmation.ContextRowView;
import com.facebook.widget.text.textwithentitiesview.TextWithEntitiesView;
import com.google.common.collect.ImmutableList;

/* renamed from: X.IdX */
/* loaded from: classes8.dex */
public final class C38975IdX extends LMA {
    public FbUserSession A00;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.LMA
    public /* bridge */ /* synthetic */ void A0A(FbUserSession fbUserSession, InterfaceC44120KrQ interfaceC44120KrQ) {
        ImageView imageView;
        Resources resources;
        Drawable drawableA06;
        K4Z k4z;
        SY2 sy2;
        String strA0k;
        C49697Nuh c49697Nuh = (C49697Nuh) interfaceC44120KrQ;
        ConfirmationConfigurationComponentRowView confirmationConfigurationComponentRowView = (ConfirmationConfigurationComponentRowView) this.A0I;
        C58462jc c58462jc = c49697Nuh.A02;
        if (c58462jc != null) {
            confirmationConfigurationComponentRowView.A00.setText(c58462jc.A0k());
            confirmationConfigurationComponentRowView.A00.setVisibility(0);
        }
        C58462jc c58462jc2 = c49697Nuh.A01;
        if (c58462jc2 != null && (strA0k = c58462jc2.A0k()) != null) {
            ImmutableList.Builder builder = ImmutableList.builder();
            C4GG it = c58462jc2.A1K(-288113398, 1689239911).iterator();
            while (it.hasNext()) {
                TreeJNI treeJNI = (TreeJNI) it.next();
                C64Z c64z = (C64Z) C58482jf.A00().newTreeBuilder(AbstractC56223RyW.A00(5), C64Z.class, -378253412);
                c64z.A07("length", ECG.A01(treeJNI));
                c64z.A07("offset", ECG.A02(treeJNI));
                builder.add((Object) c64z.getResult(C58462jc.class, -378253412));
            }
            TextWithEntitiesView textWithEntitiesView = confirmationConfigurationComponentRowView.A01;
            ImmutableList immutableListBuild = builder.build();
            SpannableStringBuilder spannableStringBuilderA0A = AbstractC165607oQ.A0A(strA0k);
            C4GG it2 = immutableListBuild.iterator();
            while (it2.hasNext()) {
                TreeJNI treeJNI2 = (TreeJNI) it2.next();
                try {
                    C40924JYd c40924JYdA01 = AbstractC41008Jaf.A01(strA0k, ECG.A02(treeJNI2), ECG.A01(treeJNI2));
                    int i = c40924JYdA01.A01;
                    int i2 = i + c40924JYdA01.A00;
                    int i3 = textWithEntitiesView.A06;
                    if (i3 >= 0) {
                        spannableStringBuilderA0A.setSpan(new StyleSpan(i3), i, i2, 18);
                    }
                } catch (J08 e) {
                    C18960nH.A0J("TextWithEntitiesView", e.getMessage(), e);
                }
            }
            textWithEntitiesView.setText(spannableStringBuilderA0A);
            confirmationConfigurationComponentRowView.A01.setVisibility(0);
        }
        C58462jc c58462jc3 = c49697Nuh.A00;
        if (c58462jc3 != null) {
            String strA0t = c58462jc3.A0t(54983482);
            if (!strA0t.equals("PaymentContextRowExtension")) {
                throw AnonymousClass001.A0q(AbstractC10760Rg.A0Z("Unsupported confirmation configuration extension ", strA0t));
            }
            ViewGroup viewGroup = (ViewGroup) confirmationConfigurationComponentRowView.requireViewById(R.id._name_removed__res_0x7f0b05a0);
            ContextRowView contextRowView = (ContextRowView) ECH.A06(confirmationConfigurationComponentRowView).inflate(C01932._name_removed__res_0x7f1e080a, viewGroup, false);
            boolean booleanValue = c58462jc3.getBooleanValue(-464089615);
            Context context = contextRowView.getContext();
            int iA03 = AbstractC22353AkE.A03(context, booleanValue ? EnumC41571rt.A2H : EnumC41571rt.A1X);
            HT4 ht4A0J = C18N.A0J(c58462jc3, C58462jc.class, 1253013930, 1960409758);
            if (ht4A0J != null) {
                contextRowView.A02.setText(ht4A0J.A0k());
                contextRowView.A02.setVisibility(0);
                contextRowView.A02.setTextColor(iA03);
            }
            HT4 ht4A0J2 = C18N.A0J(c58462jc3, C58462jc.class, -1069292761, 1415238025);
            if (ht4A0J2 != null) {
                contextRowView.A01.setText(ht4A0J2.A0k());
                contextRowView.A01.setVisibility(0);
                if (booleanValue) {
                    contextRowView.A01.setTextColor(iA03);
                }
            }
            String strA0t2 = c58462jc3.A0t(-1390617967);
            if (strA0t2 != null) {
                switch (strA0t2.hashCode()) {
                    case -2056435475:
                        if (strA0t2.equals("note-stack")) {
                            imageView = contextRowView.A00;
                            resources = context.getResources();
                            k4z = contextRowView.A03;
                            sy2 = SY2.ADj;
                            drawableA06 = k4z.A05(context, sy2, EnumC40079Izt.SIZE_16, EnumC40081Izv.OUTLINE);
                            imageView.setImageDrawable(C45801zo.A00(resources, drawableA06, iA03));
                            contextRowView.A00.setVisibility(0);
                            break;
                        }
                        throw AnonymousClass001.A0q(AbstractC10760Rg.A0Z("Unsupported confirmation configuration action ", strA0t2));
                    case -1356302904:
                        if (strA0t2.equals("checkmark-circle")) {
                            imageView = contextRowView.A00;
                            resources = context.getResources();
                            k4z = contextRowView.A03;
                            sy2 = SY2.A5E;
                            drawableA06 = k4z.A05(context, sy2, EnumC40079Izt.SIZE_16, EnumC40081Izv.OUTLINE);
                            imageView.setImageDrawable(C45801zo.A00(resources, drawableA06, iA03));
                            contextRowView.A00.setVisibility(0);
                            break;
                        }
                        throw AnonymousClass001.A0q(AbstractC10760Rg.A0Z("Unsupported confirmation configuration action ", strA0t2));
                    case -807062458:
                        if (strA0t2.equals("package")) {
                            imageView = contextRowView.A00;
                            resources = context.getResources();
                            drawableA06 = contextRowView.A03.A06(context, EnumC40079Izt.SIZE_16, EnumC40081Izv.OUTLINE, "PACKAGE");
                            imageView.setImageDrawable(C45801zo.A00(resources, drawableA06, iA03));
                            contextRowView.A00.setVisibility(0);
                            break;
                        }
                        throw AnonymousClass001.A0q(AbstractC10760Rg.A0Z("Unsupported confirmation configuration action ", strA0t2));
                    default:
                        throw AnonymousClass001.A0q(AbstractC10760Rg.A0Z("Unsupported confirmation configuration action ", strA0t2));
                }
            }
            viewGroup.addView(contextRowView);
        }
    }

    @Override // p000X.LMA
    public void A0B(AbstractC48678NGv abstractC48678NGv) {
    }
}
