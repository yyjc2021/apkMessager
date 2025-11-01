package p000X;

import android.content.SharedPreferences;
import android.view.View;
import com.facebook.rsys.call.gen.CallParticipant;
import com.facebook.rsys.callinfo.gen.UserProfile;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes6.dex */
public final class E43 extends C0RQ implements Function2 {

    /* renamed from: $t */
    public final int f1574$t;
    public final Object A00;
    public final String A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E43(String str, Object obj, int i) {
        super(2);
        this.f1574$t = i;
        this.A00 = obj;
        this.A01 = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003d  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        UserProfile userProfile;
        UserProfile userProfile2;
        Function0 function0;
        switch (this.f1574$t) {
            case 0:
                SharedPreferences.Editor editor = (SharedPreferences.Editor) obj;
                Map map = (Map) obj2;
                C24750yX.A0I(editor, map);
                String str = this.A01;
                LinkedHashMap linkedHashMapA10 = C18N.A10();
                Iterator itA12 = AnonymousClass001.A12(map);
                while (itA12.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                    if (C24750yX.areEqual(((C46084Lpl) entryA13.getKey()).A03, str)) {
                        AbstractC93754aD.A1P(linkedHashMapA10, entryA13);
                    }
                }
                Iterator it = linkedHashMapA10.keySet().iterator();
                while (it.hasNext()) {
                    editor.remove(((C46084Lpl) it.next()).A00());
                }
                return C0Es.A00;
            case 1:
                C80113nm c80113nm = (C80113nm) obj2;
                String str2 = c80113nm != null ? c80113nm.A04 : null;
                String str3 = this.A01;
                if (str3 != null && str2 != null && !str3.equals(str2)) {
                    C43021uj c43021uj = (C43021uj) this.A00;
                    c43021uj.A01 = c80113nm.A01(new HK8(c80113nm, c43021uj, str3, 2), true);
                }
                return C0Es.A00;
            case 2:
                AbstractCollection abstractCollection = (AbstractCollection) obj2;
                if (abstractCollection != null && (!(abstractCollection instanceof Collection) || !abstractCollection.isEmpty())) {
                    Iterator it2 = abstractCollection.iterator();
                    while (it2.hasNext()) {
                        CallParticipant callParticipant = (CallParticipant) it2.next();
                        if (callParticipant != null && (userProfile = callParticipant.userProfile) != null && userProfile.contactTypeExact == 4) {
                            ((C8GT) this.A00).A04(this.A01, C0RG.A0u);
                        }
                    }
                }
                return C0Es.A00;
            case 3:
                CallParticipant callParticipant2 = (CallParticipant) obj2;
                if (callParticipant2 != null && (userProfile2 = callParticipant2.userProfile) != null && userProfile2.contactTypeExact == 4) {
                    ((C8GT) this.A00).A04(this.A01, C0RG.A0u);
                }
                return C0Es.A00;
            case 4:
                InterfaceC50513OWf interfaceC50513OWf = (InterfaceC50513OWf) obj;
                List list = (List) obj2;
                C24750yX.A0I(interfaceC50513OWf, list);
                if (interfaceC50513OWf.BAn() != MGn.A0A || list.isEmpty()) {
                    ((InterfaceC09350Kg) this.A00).resumeWith(null);
                } else {
                    OYk oYk = (OYk) AbstractC12100Xa.A0U(list);
                    oYk.AF2(this.A01);
                    ((InterfaceC09350Kg) this.A00).resumeWith(oYk);
                }
                return C0Es.A00;
            case 5:
                AbstractC22352AkD.A1P(obj);
                AbstractC22352AkD.A1P(obj2);
                return Float.valueOf(C81673qg.A00.A00(AbstractC22353AkE.A0R(this.A00), this.A01, 94.0f));
            default:
                View view = (View) obj2;
                C24750yX.A0G(view, 1);
                C25273Bta c25273Bta = (C25273Bta) this.A00;
                Integer num = c25273Bta.A01;
                if (num != null) {
                    int iIntValue = num.intValue();
                    List list2 = c25273Bta.A02;
                    if (iIntValue < list2.size()) {
                        String str4 = this.A01;
                        if (view.findViewWithTag(str4) != null) {
                            list2.get(iIntValue);
                            if (!str4.equals("IMPLEMENTATION")) {
                                throw C18O.A0T("No implementation bound to key: %s", new Object[]{str4});
                            }
                        }
                        function0 = C29653Dw8.A00;
                    } else {
                        function0 = C29652Dw7.A00;
                    }
                }
                return new C2K7(function0);
        }
    }
}
