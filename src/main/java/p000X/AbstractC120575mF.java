package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.Constants;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.quickpromotion.model.CustomRenderType;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.facebook.quickpromotion.protocol.QuickPromotionDefinitionsFetchResult;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* renamed from: X.5mF */
/* loaded from: classes4.dex */
public abstract class AbstractC120575mF extends K9D implements InterfaceC50833Of3, InterfaceC164617mU, InterfaceC165337nn {
    public final C61002pe A00;
    public final FbUserSession A01;
    public final Class A02;
    public final Class A03;

    public AbstractC120575mF(Context context) {
        C24750yX.A0G(context, 1);
        C271918d c271918d = new C271918d(context, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06((InterfaceC90234Iy) c271918d.get());
        this.A01 = fbUserSessionA06;
        AbstractC272018e.A05(131679);
        this.A00 = new C61002pe(context, fbUserSessionA06, this);
        this.A02 = QuickPromotionDefinitionsFetchResult.class;
        this.A03 = InterfaceC61012pg.class;
    }

    public long A00() {
        return 900000L;
    }

    public long A01() {
        return 0L;
    }

    public Intent A02(Context context) {
        return new Intent();
    }

    public InterstitialTrigger A03() {
        return null;
    }

    public String A04() {
        return this instanceof C121195nM ? "Tab Bar Extension" : this instanceof C119445k8 ? "Messenger Android Thread View Bottomsheet" : "Messenger Thread View Banner";
    }

    public Set A05() {
        ImmutableSet immutableSetA04;
        if (this instanceof C119445k8) {
            immutableSetA04 = ImmutableSet.A03(QuickPromotionDefinition.TemplateType.A05, QuickPromotionDefinition.TemplateType.A0c);
        } else {
            if (!(this instanceof C119395k1)) {
                if (!(this instanceof C121195nM)) {
                    return C18170lm.A00;
                }
                List listSingletonList = Collections.singletonList(QuickPromotionDefinition.TemplateType.A0L);
                C24750yX.A0C(listSingletonList);
                return new HashSet(listSingletonList);
            }
            immutableSetA04 = ImmutableSet.A04(QuickPromotionDefinition.TemplateType.A0C, QuickPromotionDefinition.TemplateType.A0D, QuickPromotionDefinition.TemplateType.A0g);
        }
        C24750yX.A0C(immutableSetA04);
        return immutableSetA04;
    }

    public boolean A06() {
        return (this instanceof C119445k8) || (this instanceof C121195nM);
    }

    public boolean A07() {
        return false;
    }

    public boolean A08() {
        return false;
    }

    public EnumC61062pl Aeh() {
        return null;
    }

    @Override // p000X.InterfaceC50833Of3
    public Class Ank() {
        return this.A02;
    }

    @Override // p000X.InterfaceC50833Of3
    public Class AqU() {
        return this.A03;
    }

    @Override // p000X.InterfaceC165337nn
    public Intent Au6(Context context, FbUserSession fbUserSession) {
        C24750yX.A0I(fbUserSession, context);
        Intent intentA02 = A02(context);
        C61002pe c61002pe = this.A00;
        C24750yX.A0G(intentA02, 2);
        QuickPromotionDefinition quickPromotionDefinitionA00 = C61002pe.A00(c61002pe);
        if (quickPromotionDefinitionA00 == null) {
            return null;
        }
        intentA02.putExtra(AbstractC44809L6o.A00(67), quickPromotionDefinitionA00);
        intentA02.putExtra(AbstractC44809L6o.A00(528), c61002pe.A0I.AuD());
        InterstitialTrigger interstitialTrigger = c61002pe.A01;
        if (interstitialTrigger != null) {
            intentA02.putExtra("qp_trigger", interstitialTrigger);
        }
        intentA02.putExtra("qp_fresh_impression", c61002pe.A03);
        c61002pe.A03 = false;
        if (!quickPromotionDefinitionA00.A01.contains(QuickPromotionDefinition.Attribute.A04)) {
            return intentA02;
        }
        intentA02.addFlags(268435456);
        intentA02.addFlags(Constants.LOAD_RESULT_PGO);
        return intentA02;
    }

    @Override // p000X.InterfaceC164617mU
    public long B0T() {
        return A01();
    }

    @Override // p000X.K9D, p000X.InterfaceC58382jU
    public long B0Y() {
        return 0L;
    }

    @Override // p000X.InterfaceC58382jU
    public EnumC1288965i BFM(InterstitialTrigger interstitialTrigger) {
        C24750yX.A0G(interstitialTrigger, 0);
        return this.A00.A04(interstitialTrigger);
    }

    @Override // p000X.K9D, p000X.InterfaceC58382jU
    public EnumC1288965i BFQ(InterstitialTrigger interstitialTrigger) {
        return this.A00.A04(interstitialTrigger);
    }

    @Override // p000X.InterfaceC164617mU
    public long BFs() {
        return this instanceof C121195nM ? 300000L : 0L;
    }

    @Override // p000X.InterfaceC58382jU
    public ImmutableList BLB() {
        return this.A00.A02;
    }

    @Override // p000X.InterfaceC50833Of3
    public /* bridge */ /* synthetic */ void Cif(Parcelable parcelable) {
        QuickPromotionDefinitionsFetchResult quickPromotionDefinitionsFetchResult = (QuickPromotionDefinitionsFetchResult) parcelable;
        C61002pe c61002pe = this.A00;
        C61002pe.A03(c61002pe.A04, c61002pe, null, quickPromotionDefinitionsFetchResult != null ? quickPromotionDefinitionsFetchResult.quickPromotionDefinitions : null);
    }

    @Override // p000X.InterfaceC50833Of3
    public /* bridge */ /* synthetic */ void Cig(Object obj) {
        this.A00.A07((InterfaceC61012pg) obj, null);
    }

    @Override // p000X.K9D, p000X.InterfaceC58382jU
    public void Cz2(long j) {
        this.A00.A00 = j;
    }

    /* JADX WARN: Code restructure failed: missing block: B:136:0x0067, code lost:
    
        if (r1.contains(r2) != false) goto L119;
     */
    /* JADX WARN: Removed duplicated region for block: B:149:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x00c3  */
    @Override // p000X.InterfaceC164617mU
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C124745u3 DKF(QuickPromotionDefinition quickPromotionDefinition) {
        boolean z;
        Object[] objArr;
        String str;
        if (!A07() && !quickPromotionDefinition.A07()) {
            QuickPromotionDefinition.TemplateType templateType = quickPromotionDefinition.template;
            QuickPromotionDefinition.TemplateType templateType2 = QuickPromotionDefinition.TemplateType.A0L;
            if (templateType != templateType2 || quickPromotionDefinition.customRenderType != CustomRenderType.A0W || !(this instanceof AnonymousClass355)) {
                if (A08()) {
                    FbUserSession fbUserSessionA02 = C1BN.A02();
                    QuickPromotionDefinition.TemplateType templateType3 = quickPromotionDefinition.template;
                    Set setA05 = A05();
                    if (quickPromotionDefinition.A00() == null && quickPromotionDefinition.A03() == null) {
                        C61002pe c61002pe = this.A00;
                        C24750yX.A0G(fbUserSessionA02, 0);
                        if (NF0.A00(quickPromotionDefinition, (NF0) C273418w.A0D(c61002pe.A0E)) != null) {
                            if (!setA05.isEmpty()) {
                                if (!quickPromotionDefinition.A08()) {
                                    if (quickPromotionDefinition.A01() == null) {
                                    }
                                }
                            }
                        }
                        objArr = new Object[]{quickPromotionDefinition._promotionId, quickPromotionDefinition.template};
                        str = "Invalid template for promotion %s: %s";
                    }
                } else {
                    Set setA052 = A05();
                    if (!A06() || (!quickPromotionDefinition.A08() && quickPromotionDefinition.A01() == null)) {
                        C61002pe c61002pe2 = this.A00;
                        CustomRenderType customRenderType = quickPromotionDefinition.customRenderType;
                        C24750yX.A0G(customRenderType, 0);
                        C1288665f c1288665f = (C1288665f) c61002pe2.A07.A00.get();
                        if (customRenderType == CustomRenderType.A0i || c1288665f.A00.get(customRenderType) == null) {
                            CustomRenderType customRenderType2 = CustomRenderType.A0S;
                            CustomRenderType customRenderType3 = quickPromotionDefinition.customRenderType;
                            if (customRenderType2 == customRenderType3 || CustomRenderType.A0N == customRenderType3 || CustomRenderType.A0O == customRenderType3 || CustomRenderType.A0P == customRenderType3 || CustomRenderType.A0Q == customRenderType3 || CustomRenderType.A0R == customRenderType3 || CustomRenderType.A0A == customRenderType3 || CustomRenderType.A0M == customRenderType3 || CustomRenderType.A0H == customRenderType3 || CustomRenderType.A0d == customRenderType3 || CustomRenderType.A0e == customRenderType3 || CustomRenderType.A0h == customRenderType3 || CustomRenderType.A0f == customRenderType3 || CustomRenderType.A0E == customRenderType3 || CustomRenderType.A0g == customRenderType3 || CustomRenderType.A0J == customRenderType3 || CustomRenderType.A0b == customRenderType3 || CustomRenderType.A0G == customRenderType3 || CustomRenderType.A0F == customRenderType3 || CustomRenderType.A0L == customRenderType3 || CustomRenderType.A0C == customRenderType3 || CustomRenderType.A0X == customRenderType3 || CustomRenderType.A0a == customRenderType3 || CustomRenderType.A0Z == customRenderType3 || CustomRenderType.A0Y == customRenderType3 || CustomRenderType.A0j == customRenderType3) {
                                z = false;
                                if (setA052.contains(quickPromotionDefinition.template)) {
                                    objArr = new Object[]{quickPromotionDefinition._promotionId, quickPromotionDefinition.template};
                                    str = "Invalid template for promotion %s: %s";
                                } else if (quickPromotionDefinition.template == templateType2 && z) {
                                    objArr = new Object[]{quickPromotionDefinition._promotionId, quickPromotionDefinition.customRenderType};
                                    str = "Invalid custom render type for promotion %s: %s";
                                }
                            } else {
                                z = true;
                                if (CustomRenderType.A0T == customRenderType3) {
                                }
                                if (setA052.contains(quickPromotionDefinition.template)) {
                                }
                            }
                        }
                    }
                }
                String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe(str, objArr);
                C24750yX.A0C(strLocaleSafe);
                return AbstractC124735u2.A03(strLocaleSafe);
            }
        }
        return AbstractC124735u2.A00();
    }
}
