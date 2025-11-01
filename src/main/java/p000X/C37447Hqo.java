package p000X;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import com.meta.metaai.imagine.creation.impl.data.ImagineGenerationImageRepository;
import com.meta.metaai.imagine.creation.model.ImagineCreateParams;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.service.model.ImagineSuggestion;
import com.meta.metaai.imagine.service.model.SpotlightItem;
import com.meta.metaai.shared.nux.data.MetaAINuxRepository;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Hqo, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37447Hqo extends AndroidViewModel {
    public Application A00;
    public AnonymousClass473 A01;
    public C41805Jnw A02;
    public C41854JqZ A03;
    public C42000JtW A04;
    public ImagineGenerationImageRepository A05;
    public C41688Jlp A06;
    public ImagineCreateParams A07;
    public SpotlightItem A08;
    public MetaAINuxRepository A09;
    public Function0 A0A;
    public Function0 A0B;
    public Function1 A0C;
    public Function1 A0D;
    public Function1 A0E;
    public Function1 A0F;
    public Function1 A0G;
    public Function1 A0H;
    public InterfaceC880948m A0I;
    public C0WC A0J;
    public C0WF A0K;

    public final void A00(SpotlightItem spotlightItem) {
        Object value;
        C40337JAg c40337JAg;
        this.A08 = spotlightItem;
        if (this.A0I.BV1()) {
            this.A0I.ADv(null);
            C42000JtW c42000JtW = this.A04;
            C0K4 c0k4 = c42000JtW.A05;
            AbstractC36435HSq.A0y(c0k4).markerEnd(325715894, (short) 4);
            AbstractC36435HSq.A0y(c0k4).markerEnd(325725822, (short) 4);
            c42000JtW.A00 = null;
        }
        ImagineGenerationImageRepository imagineGenerationImageRepository = this.A05;
        imagineGenerationImageRepository.A08();
        imagineGenerationImageRepository.A09();
        C0WC c0wc = this.A0J;
        do {
            value = c0wc.getValue();
            C40337JAg c40337JAg2 = (C40337JAg) value;
            String str = spotlightItem.A01;
            if (str == null) {
                str = "";
            }
            String str2 = spotlightItem.A00;
            String str3 = str2 != null ? str2 : "";
            List list = c40337JAg2.A04;
            ImageAspectRatio imageAspectRatio = c40337JAg2.A00;
            String str4 = c40337JAg2.A01;
            boolean z = c40337JAg2.A05;
            boolean z2 = c40337JAg2.A06;
            C24750yX.A0G(str, 0);
            AbstractC22363AkO.A1U(str3, list, imageAspectRatio, str4);
            c40337JAg = new C40337JAg();
            c40337JAg.A03 = str;
            c40337JAg.A02 = str3;
            c40337JAg.A04 = list;
            c40337JAg.A00 = imageAspectRatio;
            c40337JAg.A01 = str4;
            c40337JAg.A05 = z;
            c40337JAg.A06 = z2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        } while (!c0wc.AH4(value, c40337JAg));
        List list2 = spotlightItem.A02;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (Object obj : list2) {
            if (((ImagineSuggestion) obj).A0D) {
                arrayListA0t.add(obj);
            }
        }
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        Iterator it = arrayListA0t.iterator();
        while (it.hasNext()) {
            C41754Jmz c41754JmzA00 = AbstractC41824JoH.A00(this.A07.A04, (ImagineSuggestion) it.next());
            if (c41754JmzA00 != null) {
                arrayListA0t2.add(c41754JmzA00);
            }
        }
        this.A0I = ImagineGenerationImageRepository.A03(imagineGenerationImageRepository, spotlightItem, this.A07.A0E, arrayListA0t2, C42031JuB.A07(this.A01));
    }
}
