package p000X;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.4x4 */
/* loaded from: classes4.dex */
public final class C105324x4 {
    public final C273418w A00 = C273518x.A00(82874);

    public List A00(EnumC105264ww enumC105264ww, List list) {
        C105344x6 c105344x6 = (C105344x6) this.A00.A00.get();
        C44n c38171l0 = new C38171l0("queue_name", enumC105264ww.value);
        if (!list.isEmpty()) {
            ArrayList arrayList = new ArrayList(AnonymousClass177.A1Q(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new C38171l0("status", ((EnumC105334x5) it.next()).value));
            }
            C44n[] c44nArr = (C44n[]) arrayList.toArray(new C44n[0]);
            c38171l0 = AbstractC105354x7.A00(c38171l0, AbstractC105354x7.A01((C44n[]) Arrays.copyOf(c44nArr, c44nArr.length)));
        }
        return C105344x6.A00(c38171l0, c105344x6);
    }

    public void A01(C1519078v c1519078v) {
        C105344x6 c105344x6 = (C105344x6) C273418w.A0D(this.A00);
        C24750yX.A0G(c1519078v, 0);
        ContentValues contentValuesA0A = AbstractC93734aB.A0A();
        contentValuesA0A.put(AbstractC105384xA.A01.toString(), c1519078v.A07);
        contentValuesA0A.put(AbstractC105384xA.A06.toString(), c1519078v.A04.value);
        contentValuesA0A.put(AbstractC105384xA.A03.toString(), c1519078v.A03.value);
        contentValuesA0A.put(AbstractC105384xA.A05.toString(), c1519078v.A06);
        AbstractC93744aC.A15(contentValuesA0A, AbstractC105384xA.A00.toString(), c1519078v.A01);
        AbstractC93744aC.A15(contentValuesA0A, AbstractC105384xA.A09.toString(), c1519078v.A02);
        contentValuesA0A.put(AbstractC105384xA.A08.toString(), c1519078v.A05);
        C18N.A1B(contentValuesA0A, AbstractC105384xA.A04.toString(), c1519078v.A00);
        String string = AbstractC105384xA.A02.toString();
        C5I5 c5i5 = C5I4.A03;
        C23500vC c23500vCA02 = AbstractC23840wB.A02(AbstractC21220rI.A00(AbstractC23840wB.A00(String.class)), AbstractC21220rI.A00(AbstractC23840wB.A00(String.class)));
        C5I8 c5i8 = C5I7.A00;
        C47R c47rA02 = AbstractC53813Qbn.A02(c23500vCA02, c5i8);
        C24750yX.A0K(c47rA02, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
        contentValuesA0A.put(string, c5i5.A01(c1519078v.A09, c47rA02));
        String string2 = AbstractC105384xA.A07.toString();
        C47R c47rA022 = AbstractC53813Qbn.A02(AbstractC23840wB.A01(AbstractC21220rI.A00(AbstractC23840wB.A00(String.class))), c5i8);
        C24750yX.A0K(c47rA022, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
        List list = c1519078v.A08;
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayListA1R.add(((EnumC25944CKq) it.next()).value);
        }
        contentValuesA0A.put(string2, c5i5.A01(arrayListA1R, c47rA022));
        SQLiteDatabase sQLiteDatabase = ((C62982t8) C273418w.A0D(c105344x6.A00)).get();
        C24750yX.A0C(sQLiteDatabase);
        AbstractC058503g.A00(947843686);
        sQLiteDatabase.insertWithOnConflict("mutation_engine_queue", null, contentValuesA0A, 5);
        AbstractC058503g.A00(1294578115);
    }
}
