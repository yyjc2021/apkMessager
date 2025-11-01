package p000X;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.facebook.messaging.aibot.memory.activity.ManageAiMemorySettingsActivity;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.threadview.model.xma.citations.AISearchSource;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Dcm */
/* loaded from: classes6.dex */
public final class C28558Dcm implements InterfaceC44640Kzz {
    public final /* synthetic */ C188138tl A00;
    public final /* synthetic */ ThreadKey A01;
    public final /* synthetic */ CHF A02;
    public final /* synthetic */ AnonymousClass473 A03;

    public C28558Dcm(C188138tl c188138tl, ThreadKey threadKey, CHF chf, AnonymousClass473 anonymousClass473) {
        this.A02 = chf;
        this.A01 = threadKey;
        this.A00 = c188138tl;
        this.A03 = anonymousClass473;
    }

    @Override // p000X.InterfaceC44640Kzz
    public void APJ(List list, Function1 function1, int i, boolean z) {
    }

    @Override // p000X.InterfaceC44640Kzz
    public /* synthetic */ JHO BG7() {
        return new JHO();
    }

    @Override // p000X.InterfaceC44640Kzz
    public void C2L() {
        CHF chf = this.A02;
        EnumC45451zD enumC45451zD = CHF.A0I;
        C26955CmJ c26955CmJ = chf.A03;
        if (c26955CmJ != null) {
            long jA0w = this.A01.A0w();
            Context contextAZ5 = c26955CmJ.A00.AZ5();
            String strValueOf = String.valueOf(jA0w);
            C24750yX.A0I(contextAZ5, strValueOf);
            C06I c06iA0q = AbstractC22359AkK.A0q();
            Intent intentA0E = C18N.A0E(contextAZ5, ManageAiMemorySettingsActivity.class);
            intentA0E.putExtra("THREAD_ID", strValueOf);
            AbstractC22354AkF.A10(contextAZ5, intentA0E, c06iA0q);
        }
    }

    @Override // p000X.InterfaceC44640Kzz
    public void C9O(View view, AnonymousClass473 anonymousClass473, AbstractC40254J6r abstractC40254J6r, float f, float f2) {
        if (!(abstractC40254J6r instanceof C7MY)) {
            if (!(abstractC40254J6r instanceof C7MZ) && !(abstractC40254J6r instanceof C155057Ma) && !(abstractC40254J6r instanceof C155067Mb)) {
                throw C18N.A16();
            }
            return;
        }
        JAT jat = ((C7MY) abstractC40254J6r).A00;
        AISearchSource aISearchSource = new AISearchSource(jat.A03, null, jat.A04, null, null);
        CHF chf = this.A02;
        EnumC45451zD enumC45451zD = CHF.A0I;
        chf.A05.But(this.A01, aISearchSource, null, "", f, f2);
    }

    @Override // p000X.InterfaceC44640Kzz
    public void CEE(View view, AnonymousClass473 anonymousClass473, List list, int i, boolean z) {
        C24750yX.A0G(list, 0);
        CHF chf = this.A02;
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayListA1R.add(CHF.A00((C42864KOm) it.next()));
        }
        if (arrayListA1R.contains(null)) {
            return;
        }
        List listA0j = AbstractC12100Xa.A0j(arrayListA1R);
        EnumC45451zD enumC45451zD = CHF.A0I;
        chf.A0D.Bv3(AbstractC93734aB.A0B(view), (C23907BQk) listA0j.get(i), listA0j, z);
    }

    @Override // p000X.InterfaceC44640Kzz
    public void CFL(boolean z) {
        CHF chf = this.A02;
        EnumC45451zD enumC45451zD = CHF.A0I;
        C5O2 c5o2Aid = ((C1280061e) AbstractC29061Hl.A06(chf.A00, 83160)).Aid(this.A01);
        C61Y c61y = c5o2Aid.A01;
        C24750yX.A0G(c61y, 2);
        InterfaceC164647mX interfaceC164647mX = (InterfaceC164647mX) this.A00.A02;
        C24750yX.A0G(interfaceC164647mX, 0);
        C130546Ci c130546Ci = (C130546Ci) c5o2Aid.A02.get();
        if (c130546Ci == null) {
            c130546Ci = C130546Ci.A01;
        }
        String str = ((AbstractC187088rA) interfaceC164647mX).A08;
        Map map = c130546Ci.A00;
        if (C18O.A1Y(map.get(str), false)) {
            return;
        }
        Object obj = map.get(str);
        Boolean boolValueOf = Boolean.valueOf(z);
        if (C24750yX.areEqual(obj, boolValueOf)) {
            return;
        }
        if (str != null && boolValueOf != null) {
            LinkedHashMap linkedHashMapA10 = map.isEmpty() ? C18N.A10() : new LinkedHashMap(map);
            linkedHashMapA10.put(str, boolValueOf);
            c130546Ci = new C130546Ci(C05A.A0A(linkedHashMapA10));
        }
        c61y.A00(c130546Ci);
    }

    @Override // p000X.InterfaceC44640Kzz
    public /* synthetic */ void COb(Context context, AnonymousClass473 anonymousClass473, String str) {
        C18P.A1J(context, anonymousClass473);
        InterfaceC22272Ais.A00.A00(context, anonymousClass473, C0RG.A00, C0RG.A0Y, str);
    }

    @Override // p000X.InterfaceC44640Kzz
    public void CR0() {
        if (C6EI.A0G((InterfaceC164647mX) this.A00.A02) && CHF.A02(this.A01, this.A03)) {
            CFL(false);
        }
    }

    @Override // p000X.InterfaceC44640Kzz
    public void CSc() {
        CHF chf = this.A02;
        EnumC45451zD enumC45451zD = CHF.A0I;
        chf.A07.C47(((AbstractC187088rA) ((InterfaceC164647mX) this.A00.A02)).A08);
        CFL(false);
    }

    @Override // p000X.InterfaceC44640Kzz
    public boolean D90() {
        return false;
    }
}
