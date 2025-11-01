package p000X;

import android.preference.Preference;
import com.facebook.quickpromotion.debug.QuickPromotionFiltersActivity;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* renamed from: X.Nad */
/* loaded from: classes9.dex */
public final class C48768Nad implements Preference.OnPreferenceClickListener {
    public final QuickPromotionFiltersActivity A00;
    public final QuickPromotionDefinition.ContextualFilter.Type A01;
    public final /* synthetic */ C48056Msq A02;

    public C48768Nad(C48056Msq c48056Msq, QuickPromotionFiltersActivity quickPromotionFiltersActivity, QuickPromotionDefinition.ContextualFilter.Type type) {
        this.A02 = c48056Msq;
        this.A00 = quickPromotionFiltersActivity;
        this.A01 = type;
    }

    @Override // android.preference.Preference.OnPreferenceClickListener
    public boolean onPreferenceClick(Preference preference) {
        QuickPromotionFiltersActivity quickPromotionFiltersActivity = this.A00;
        QuickPromotionDefinition.ContextualFilter.Type type = this.A01;
        EnumC124885uJ[] enumC124885uJArrValues = EnumC124885uJ.values();
        C41804Jnv c41804Jnv = new C41804Jnv(quickPromotionFiltersActivity);
        c41804Jnv.A0B(type.name());
        CharSequence[] charSequenceArr = new CharSequence[enumC124885uJArrValues.length];
        int i = 0;
        for (EnumC124885uJ enumC124885uJ : enumC124885uJArrValues) {
            charSequenceArr[i] = enumC124885uJ.filterStateCaption;
            i++;
        }
        int iA05 = C18N.A05(C273418w.A0B(quickPromotionFiltersActivity.A01), AbstractC121185nL.A00(type));
        DialogInterfaceOnClickListenerC48741NQe dialogInterfaceOnClickListenerC48741NQe = new DialogInterfaceOnClickListenerC48741NQe(7, charSequenceArr, quickPromotionFiltersActivity, type);
        JXT jxt = c41804Jnv.A01;
        jxt.A0L = charSequenceArr;
        jxt.A04 = dialogInterfaceOnClickListenerC48741NQe;
        jxt.A00 = iA05;
        jxt.A0J = true;
        AbstractC44810L6p.A1E(c41804Jnv);
        return true;
    }
}
