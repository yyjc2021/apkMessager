package p000X;

import android.app.Application;
import android.text.Editable;
import android.text.TextWatcher;
import androidx.lifecycle.AndroidViewModel;
import com.meta.metaai.imagine.creation.impl.data.ImagineGenerationImageRepository;
import com.meta.metaai.imagine.creation.model.ImagineCreateParams;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.model.PromptParams;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import com.meta.metaai.imagine.service.model.ImagineSuggestion;
import com.meta.metaai.imagine.service.model.SuggestionsPromptMetadata;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Hr2 */
/* loaded from: classes8.dex */
public final class C37457Hr2 extends AndroidViewModel implements TextWatcher {
    public Application A00;
    public AnonymousClass473 A01;
    public C41805Jnw A02;
    public C41854JqZ A03;
    public C42000JtW A04;
    public ImagineGenerationImageRepository A05;
    public C41688Jlp A06;
    public ImagineCreateParams A07;
    public Function0 A08;
    public Function1 A09;
    public Function1 A0A;
    public Function1 A0B;
    public Function1 A0C;
    public InterfaceC880948m A0D;
    public C0WC A0E;
    public C0WF A0F;
    public boolean A0G;
    public boolean A0H;
    public ImagineSuggestion A0I;

    public static final String A00(C37457Hr2 c37457Hr2, String str) {
        String str2;
        String strA0r = AbstractC93744aC.A0r(str);
        ImagineSuggestion imagineSuggestion = c37457Hr2.A0I;
        return C24750yX.areEqual(strA0r, (imagineSuggestion == null || (str2 = imagineSuggestion.A08) == null) ? null : AbstractC93744aC.A0r(str2)) ? "suggested" : "user_generated";
    }

    public final void A01(ImagineGeneratedMedia imagineGeneratedMedia, String str) {
        Object value;
        String strA0N;
        List list;
        int i;
        ImageAspectRatio imageAspectRatio;
        boolean z;
        boolean z2;
        boolean z3;
        String str2;
        boolean z4;
        boolean z5;
        Integer num;
        C24750yX.A0G(str, 0);
        ImagineSuggestion imagineSuggestion = this.A0I;
        if (str.equals(imagineSuggestion != null ? imagineSuggestion.A08 : null)) {
            A02(imagineSuggestion);
            return;
        }
        if (this.A0D.BV1()) {
            this.A0D.ADv(null);
            this.A05.A08();
        }
        ImagineGenerationImageRepository imagineGenerationImageRepository = this.A05;
        imagineGenerationImageRepository.A04.A00.evictAll();
        imagineGenerationImageRepository.A09();
        C0WC c0wc = this.A0E;
        do {
            value = c0wc.getValue();
            C40960JZp c40960JZp = (C40960JZp) value;
            strA0N = str.length() > 0 ? AbstractC10760Rg.A0N(AbstractC93734aB.A18(str, 1), Character.toUpperCase(str.charAt(0))) : str;
            list = c40960JZp.A04;
            i = c40960JZp.A00;
            imageAspectRatio = c40960JZp.A01;
            z = c40960JZp.A06;
            z2 = c40960JZp.A09;
            z3 = c40960JZp.A08;
            str2 = c40960JZp.A02;
            z4 = c40960JZp.A05;
            z5 = c40960JZp.A0A;
            C24750yX.A0G(strA0N, 6);
        } while (!c0wc.AH4(value, new C40960JZp(imageAspectRatio, strA0N, str2, list, i, z, z2, z3, z4, z5)));
        boolean zA1S = AnonymousClass001.A1S(imagineGeneratedMedia);
        ImagineCreateParams imagineCreateParams = this.A07;
        int i2 = imagineCreateParams.A00 - (zA1S ? 1 : 0);
        boolean z6 = imagineCreateParams.A0W;
        AnonymousClass473 anonymousClass473 = this.A01;
        boolean zA07 = C42031JuB.A07(anonymousClass473);
        C24750yX.A0G(anonymousClass473, 0);
        C1BN.A0A();
        boolean zA1X = C18N.A1X(C1CO.A08(), 36324217755358615L);
        C1BN.A0A();
        boolean zA1X2 = C18N.A1X(C1CO.A08(), 36324217756013982L);
        boolean z7 = !this.A0G;
        C41754Jmz c41754Jmz = imagineGeneratedMedia != null ? new C41754Jmz(null, imagineGeneratedMedia, C0RG.A01, str) : null;
        AnonymousClass473 anonymousClass4732 = this.A01;
        ImagineCreateParams imagineCreateParams2 = this.A07;
        boolean z8 = false;
        if (AbstractC41824JoH.A02(anonymousClass4732, imagineCreateParams2) && (num = imagineCreateParams2.A0E) != C0RG.A00) {
            if (num == C0RG.A0C) {
                z8 = this.A0H;
            } else if (num == C0RG.A01) {
                z8 = true;
            }
        }
        this.A0D = imagineGenerationImageRepository.A07(c41754Jmz, null, str, null, i2, false, z8, z6, zA07, zA1X, zA1X2, z7);
    }

    public final void A02(ImagineSuggestion imagineSuggestion) {
        Object value;
        String str;
        String strA0N;
        boolean z;
        List list;
        int i;
        ImageAspectRatio imageAspectRatio;
        boolean z2;
        boolean z3;
        String str2;
        boolean z4;
        boolean z5;
        Integer num;
        String str3;
        C24750yX.A0G(imagineSuggestion, 0);
        this.A0I = imagineSuggestion;
        if (this.A0D.BV1()) {
            this.A0D.ADv(null);
            this.A05.A08();
        }
        ImagineGenerationImageRepository imagineGenerationImageRepository = this.A05;
        imagineGenerationImageRepository.A04.A00.evictAll();
        imagineGenerationImageRepository.A09();
        C0WC c0wc = this.A0E;
        do {
            value = c0wc.getValue();
            C40960JZp c40960JZp = (C40960JZp) value;
            str = imagineSuggestion.A08;
            strA0N = str;
            if (str.length() > 0) {
                strA0N = AbstractC10760Rg.A0N(AbstractC93734aB.A18(str, 1), Character.toUpperCase(str.charAt(0)));
            }
            z = !imagineSuggestion.A0C;
            list = c40960JZp.A04;
            i = c40960JZp.A00;
            imageAspectRatio = c40960JZp.A01;
            z2 = c40960JZp.A06;
            z3 = c40960JZp.A09;
            str2 = c40960JZp.A02;
            z4 = c40960JZp.A05;
            z5 = c40960JZp.A0A;
            C24750yX.A0G(strA0N, 6);
        } while (!c0wc.AH4(value, new C40960JZp(imageAspectRatio, strA0N, str2, list, i, z2, z3, z, z4, z5)));
        SuggestionsPromptMetadata suggestionsPromptMetadata = imagineSuggestion.A04;
        boolean z6 = !(suggestionsPromptMetadata == null || (str3 = suggestionsPromptMetadata.A01) == null || AbstractC18130li.A0Q(str3));
        String str4 = imagineSuggestion.A05;
        ImagineCreateParams imagineCreateParams = this.A07;
        int i2 = imagineCreateParams.A00;
        boolean z7 = imagineCreateParams.A0W;
        AnonymousClass473 anonymousClass473 = this.A01;
        boolean zA07 = C42031JuB.A07(anonymousClass473);
        C24750yX.A0G(anonymousClass473, 0);
        C1BN.A0A();
        boolean zA1X = C18N.A1X(C1CO.A08(), 36324217755358615L);
        C1BN.A0A();
        boolean zA1X2 = C18N.A1X(C1CO.A08(), 36324217756013982L);
        boolean z8 = !this.A0G;
        AnonymousClass473 anonymousClass4732 = this.A01;
        ImagineCreateParams imagineCreateParams2 = this.A07;
        boolean zA02 = AbstractC41824JoH.A02(anonymousClass4732, imagineCreateParams2);
        boolean z9 = false;
        if (zA02 && (num = imagineCreateParams2.A0E) != C0RG.A00) {
            if (num == C0RG.A0C) {
                z9 = this.A0H;
            } else if (num == C0RG.A01 && !z6) {
                z9 = true;
            }
        }
        C41754Jmz c41754JmzA00 = AbstractC41824JoH.A00(imagineCreateParams.A04, imagineSuggestion);
        if (!imagineSuggestion.A0D || imagineCreateParams.A0F != C0RG.A01) {
            c41754JmzA00 = null;
        }
        this.A0D = imagineGenerationImageRepository.A07(c41754JmzA00, suggestionsPromptMetadata, str, str4, i2, true, z9, z7, zA07, zA1X, zA1X2, z8);
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        PromptParams promptParams = this.A07.A09;
        String str = promptParams != null ? promptParams.A01 : null;
        String strA0r = AbstractC93744aC.A0r(String.valueOf(charSequence));
        boolean z = false;
        if ((str == null || !C24750yX.areEqual(strA0r, str)) && (this.A0H || strA0r.length() <= 1)) {
            z = true;
        }
        this.A0H = z;
    }
}
