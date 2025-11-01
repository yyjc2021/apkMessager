package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.secure.strictmodedi.StrictModeDI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: X.QaX */
/* loaded from: classes10.dex */
public abstract class AbstractC53762QaX {
    public boolean A00;
    public C53942QjS A01;

    public static Iterable A02(AbstractC53762QaX abstractC53762QaX) {
        return (Iterable) abstractC53762QaX.A04().A06.getValue();
    }

    public static List A03(AbstractC53762QaX abstractC53762QaX) {
        return (List) abstractC53762QaX.A04().A05.getValue();
    }

    public final C53942QjS A04() {
        C53942QjS c53942QjS = this.A01;
        if (c53942QjS != null) {
            return c53942QjS;
        }
        throw AnonymousClass001.A0P("You cannot access the Navigator's state until the Navigator is attached");
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AbstractC53780Qb1 A05(Bundle bundle, AbstractC53780Qb1 abstractC53780Qb1, C52875Puv c52875Puv) {
        Intent intent;
        int intExtra;
        String strEncode;
        AbstractC53932QjC abstractC53932QjC;
        if (!(this instanceof C51527Oum)) {
            return abstractC53780Qb1;
        }
        C51527Oum c51527Oum = (C51527Oum) this;
        C51511OuW c51511OuW = (C51511OuW) abstractC53780Qb1;
        C24750yX.A0G(c51511OuW, 0);
        Intent intent2 = c51511OuW.A00;
        if (intent2 == null) {
            throw AnonymousClass001.A0P(AbstractC10760Rg.A0i("Destination ", " does not have an Intent set.", c51511OuW.A03.A00));
        }
        Intent intent3 = new Intent(intent2);
        if (bundle != null) {
            intent3.putExtras(bundle);
            String str = c51511OuW.A01;
            if (str != null && str.length() != 0) {
                StringBuffer stringBuffer = new StringBuffer();
                Matcher matcher = Pattern.compile("\\{(.+?)\\}").matcher(str);
                while (matcher.find()) {
                    String strGroup = matcher.group(1);
                    C24750yX.A0F(strGroup);
                    C24750yX.A0G(strGroup, 1);
                    if (!bundle.containsKey(strGroup)) {
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("Could not find ");
                        sbA0k.append(strGroup);
                        sbA0k.append(" in ");
                        sbA0k.append(bundle);
                        sbA0k.append(" to fill data pattern ");
                        throw AnonymousClass001.A0M(str, sbA0k);
                    }
                    matcher.appendReplacement(stringBuffer, "");
                    C52863Puj c52863Puj = (C52863Puj) C05A.A0A(c51511OuW.A03.A05).get(strGroup);
                    if (c52863Puj == null || (abstractC53932QjC = c52863Puj.A00) == null) {
                        strEncode = Uri.encode(String.valueOf(bundle.get(strGroup)));
                    } else {
                        Object objA01 = abstractC53932QjC.A01(bundle, strGroup);
                        if (abstractC53932QjC instanceof C51521Oug) {
                            String str2 = (String) objA01;
                            if (str2 != null) {
                                strEncode = Uri.encode(str2, null);
                                C24750yX.A0C(strEncode);
                            } else {
                                strEncode = StrictModeDI.empty;
                            }
                        } else {
                            strEncode = String.valueOf(objA01);
                        }
                        if (strEncode == null) {
                        }
                    }
                    stringBuffer.append(strEncode);
                }
                matcher.appendTail(stringBuffer);
                intent3.setData(Uri.parse(stringBuffer.toString()));
            }
        }
        Activity activity = c51527Oum.A00;
        if (activity == null) {
            intent3.addFlags(268435456);
        }
        if (c52875Puv != null && c52875Puv.A08) {
            intent3.addFlags(Kaleidoscope.KS_CLASSIFY_SKIP_FORMAT_IDENTIFICATION);
        }
        if (activity != null && (intent = activity.getIntent()) != null && (intExtra = intent.getIntExtra("android-support-navigation:ActivityNavigator:current", 0)) != 0) {
            intent3.putExtra("android-support-navigation:ActivityNavigator:source", intExtra);
        }
        intent3.putExtra("android-support-navigation:ActivityNavigator:current", c51511OuW.A03.A00);
        Context context = c51527Oum.A01;
        Resources resources = context.getResources();
        if (c52875Puv != null) {
            int i = c52875Puv.A02;
            int i2 = c52875Puv.A03;
            if ((i <= 0 || !C24750yX.areEqual(resources.getResourceTypeName(i), "animator")) && (i2 <= 0 || !C24750yX.areEqual(resources.getResourceTypeName(i2), "animator"))) {
                intent3.putExtra("android-support-navigation:ActivityNavigator:popEnterAnim", i);
                C24750yX.A0F(intent3.putExtra("android-support-navigation:ActivityNavigator:popExitAnim", i2));
            } else {
                StringBuilder sbA0k2 = AnonymousClass001.A0k();
                sbA0k2.append("Activity destinations do not support Animator resource. Ignoring popEnter resource ");
                sbA0k2.append(resources.getResourceName(i));
                sbA0k2.append(" and popExit resource ");
                sbA0k2.append(resources.getResourceName(i2));
                Log.w("ActivityNavigator", AnonymousClass001.A0Z(c51511OuW, " when launching ", sbA0k2));
            }
        }
        context.startActivity(intent3);
        if (c52875Puv != null && activity != null) {
            int i3 = c52875Puv.A00;
            int i4 = c52875Puv.A01;
            if ((i3 <= 0 || !C24750yX.areEqual(resources.getResourceTypeName(i3), "animator")) && (i4 <= 0 || !C24750yX.areEqual(resources.getResourceTypeName(i4), "animator"))) {
                if (i3 < 0) {
                    if (i4 >= 0) {
                        i3 = 0;
                    }
                }
                if (i4 < 0) {
                    i4 = 0;
                }
                activity.overridePendingTransition(i3, i4);
                return null;
            }
            StringBuilder sbA0k3 = AnonymousClass001.A0k();
            sbA0k3.append("Activity destinations do not support Animator resource. Ignoring enter resource ");
            sbA0k3.append(resources.getResourceName(i3));
            sbA0k3.append(" and exit resource ");
            sbA0k3.append(resources.getResourceName(i4));
            Log.w("ActivityNavigator", AnonymousClass001.A0Z(c51511OuW, "when launching ", sbA0k3));
            return null;
        }
        return null;
    }

    public void A06(C53942QjS c53942QjS) {
        C24750yX.A0G(c53942QjS, 0);
        this.A01 = c53942QjS;
        this.A00 = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A07(C52875Puv c52875Puv, List list) {
        if (this instanceof C51529Ouo) {
            C51529Ouo c51529Ouo = (C51529Ouo) this;
            if (c51529Ouo.A02.A1S()) {
                return;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C54193Qy1 c54193Qy1A0S = AbstractC50863Ofy.A0S(it);
                boolean zIsEmpty = A03(c51529Ouo).isEmpty();
                if (c52875Puv == null || zIsEmpty || !c52875Puv.A07) {
                    C0A7 c0a7A00 = C51529Ouo.A00(c54193Qy1A0S, c52875Puv, c51529Ouo);
                    if (!zIsEmpty) {
                        C54193Qy1 c54193Qy1 = (C54193Qy1) AbstractC12100Xa.A0X(A03(c51529Ouo));
                        if (c54193Qy1 != null) {
                            C51529Ouo.A01(c51529Ouo, c54193Qy1.A07, false, true);
                        }
                        String str = c54193Qy1A0S.A07;
                        C51529Ouo.A01(c51529Ouo, str, false, true);
                        c0a7A00.A0X(str);
                    }
                    c0a7A00.A06();
                } else {
                    Set set = c51529Ouo.A05;
                    final String str2 = c54193Qy1A0S.A07;
                    if (set.remove(str2)) {
                        final C0X0 c0x0 = c51529Ouo.A02;
                        c0x0.A1K(new C0M8(str2) { // from class: X.0Wx
                            public final String A00;

                            {
                                this.A00 = str2;
                            }

                            @Override // p000X.C0M8
                            public boolean AVj(ArrayList arrayList, ArrayList arrayList2) {
                                return this.A01.A1Z(this.A00, arrayList, arrayList2);
                            }
                        }, false);
                    }
                }
                c51529Ouo.A04().A04(c54193Qy1A0S);
            }
            return;
        }
        if (this instanceof C51528Oun) {
            C51528Oun c51528Oun = (C51528Oun) this;
            if (c51528Oun.A01.A1S()) {
                return;
            }
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                C54193Qy1 c54193Qy1A0S2 = AbstractC50863Ofy.A0S(it2);
                C51528Oun.A00(c54193Qy1A0S2, c51528Oun).A0x(c51528Oun.A01, c54193Qy1A0S2.A07);
                C54193Qy1 c54193Qy12 = (C54193Qy1) AbstractC12100Xa.A0X(A03(c51528Oun));
                boolean zA15 = AbstractC12100Xa.A15(A02(c51528Oun), c54193Qy12);
                c51528Oun.A04().A04(c54193Qy1A0S2);
                if (c54193Qy12 != null && !zA15) {
                    c51528Oun.A04().A02(c54193Qy12);
                }
            }
            return;
        }
        if (!(this instanceof C51526Oul)) {
            Iterator it3 = C09O.A06(C09O.A0A(new C55044RYh(c52875Puv, this, 1), new C18160ll(list, 0))).iterator();
            while (it3.hasNext()) {
                A04().A03(AbstractC50863Ofy.A0S(it3));
            }
            return;
        }
        C51526Oul c51526Oul = (C51526Oul) this;
        Iterator it4 = list.iterator();
        while (it4.hasNext()) {
            C54193Qy1 c54193Qy1A0S3 = AbstractC50863Ofy.A0S(it4);
            AbstractC53780Qb1 abstractC53780Qb1 = c54193Qy1A0S3.A01;
            C24750yX.A0K(abstractC53780Qb1, "null cannot be cast to non-null type androidx.navigation.NavGraph");
            C51513OuY c51513OuY = (C51513OuY) abstractC53780Qb1;
            Bundle bundleA00 = c54193Qy1A0S3.A05.A00();
            C52824Pu3 c52824Pu3 = c51513OuY.A00;
            int i = c52824Pu3.A00;
            if (i == 0) {
                C52677PrV c52677PrV = c51513OuY.A03;
                String strValueOf = c52677PrV.A02;
                if (strValueOf == null) {
                    strValueOf = String.valueOf(c52677PrV.A00);
                }
                C24750yX.A0G(strValueOf, 0);
                if (c52824Pu3.A02.A03.A00 == 0) {
                    strValueOf = "the root navigation";
                }
                throw C18O.A0W("no start destination defined via app:startDestination for ", strValueOf);
            }
            AbstractC53780Qb1 abstractC53780Qb12 = (AbstractC53780Qb1) AbstractC07690Bw.A00(c52824Pu3.A01, i);
            if (abstractC53780Qb12 == null) {
                C52824Pu3 c52824Pu32 = c51513OuY.A00;
                String strValueOf2 = c52824Pu32.A03;
                if (strValueOf2 == null) {
                    strValueOf2 = String.valueOf(c52824Pu32.A00);
                    c52824Pu32.A03 = strValueOf2;
                }
                C24750yX.A0F(strValueOf2);
                throw C18O.A0S("navigation destination ", strValueOf2, " is not a direct child of this NavGraph");
            }
            c51526Oul.A00.A00(abstractC53780Qb12.A04).A07(c52875Puv, C24750yX.A07(c51526Oul.A04().A01(abstractC53780Qb12.A00(bundleA00), abstractC53780Qb12)));
        }
    }
}
