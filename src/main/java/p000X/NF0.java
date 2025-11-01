package p000X;

import android.content.Intent;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.google.common.collect.ImmutableMap;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes9.dex */
public final class NF0 {
    public final ImmutableMap A02;
    public final C273418w A01 = C273518x.A00(148104);
    public final C273418w A00 = AbstractC165607oQ.A0O();

    public NF0() {
        Set setA02 = C272118f.A02(330);
        C24750yX.A0C(setA02);
        ImmutableMap.Builder builderA0O = C18O.A0O();
        Iterator it = setA02.iterator();
        while (it.hasNext()) {
            builderA0O.putAll(((InterfaceC50467OUe) it.next()).Apk());
        }
        this.A02 = builderA0O.build();
    }

    public static final Class A00(QuickPromotionDefinition quickPromotionDefinition, NF0 nf0) {
        if (quickPromotionDefinition.A08()) {
            return C38983Idf.class;
        }
        if (quickPromotionDefinition.A01() != null) {
            MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C273418w.A09(nf0.A01);
            if (mobileConfigUnsafeContext.Ac4(36310521103909292L) || mobileConfigUnsafeContext.Ac4(2342153530317537707L)) {
                return C38983Idf.class;
            }
        }
        QuickPromotionDefinition.TemplateType templateType = quickPromotionDefinition.template;
        if (templateType != QuickPromotionDefinition.TemplateType.A0w) {
            return (Class) nf0.A02.get(templateType);
        }
        return null;
    }

    public final LT0 A01(Intent intent, FbUserSession fbUserSession) {
        C0NH c0nhA06;
        StringBuilder sbA0n;
        String str;
        C24750yX.A0I(fbUserSession, intent);
        QuickPromotionDefinition quickPromotionDefinition = (QuickPromotionDefinition) intent.getParcelableExtra("qp_definition");
        if (quickPromotionDefinition == null) {
            C273418w.A06(this.A00).DBI(AbstractC10760Rg.A0Z("QuickPromotionFragmentFactory", "_get_qp_from_intent"), "No qp_definition in intent");
        } else {
            Class clsA00 = A00(quickPromotionDefinition, this);
            if (clsA00 != null) {
                try {
                    LT0 lt0 = (LT0) clsA00.newInstance();
                    Bundle extras = intent.getExtras();
                    if (extras != null) {
                        AbstractC44810L6p.A17(extras, clsA00);
                    }
                    lt0.setArguments(extras);
                    return lt0;
                } catch (IllegalAccessException e) {
                    e = e;
                    c0nhA06 = C273418w.A06(this.A00);
                    sbA0n = AnonymousClass001.A0n("QuickPromotionFragmentFactory");
                    str = "_access";
                    c0nhA06.softReport(AnonymousClass001.A0e(str, sbA0n), "Unable to create QP fragment", e);
                    return null;
                } catch (InstantiationException e2) {
                    e = e2;
                    c0nhA06 = C273418w.A06(this.A00);
                    sbA0n = AnonymousClass001.A0n("QuickPromotionFragmentFactory");
                    str = "_instantiation";
                    c0nhA06.softReport(AnonymousClass001.A0e(str, sbA0n), "Unable to create QP fragment", e);
                    return null;
                }
            }
        }
        return null;
    }
}
