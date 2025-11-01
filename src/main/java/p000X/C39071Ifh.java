package p000X;

import com.google.common.base.Platform;
import com.google.common.base.Preconditions;
import com.google.common.collect.ArrayTable;
import com.google.common.collect.ContiguousSet;
import com.google.common.collect.Cut;
import com.google.common.collect.DiscreteDomain$IntegerDomain;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Range;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ifh */
/* loaded from: classes8.dex */
public class C39071Ifh extends AbstractC39072Ifi {
    public C35261ff A00;
    public ArrayTable A01;
    public ImmutableList A02;
    public ImmutableList A03;
    public boolean A04;

    /* JADX WARN: Multi-variable type inference failed */
    public C39071Ifh(C35261ff c35261ff, C58462jc c58462jc, boolean z) {
        int i;
        super(c58462jc);
        this.A04 = z;
        this.A00 = c35261ff;
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        ImmutableList.Builder builderA0x2 = AbstractC93734aB.A0x();
        C4GG c4ggA0T = AbstractC36440HSv.A0T(c58462jc, C58462jc.class, -2066124640, -362467931);
        while (true) {
            i = 0;
            if (!c4ggA0T.hasNext()) {
                break;
            }
            try {
                builderA0x2.add((Object) new JS4(ECF.A0S(c4ggA0T)));
            } catch (J05 e) {
                C18960nH.A0M("Survey Remix:", "%s %s: Invalid Response Option for question %s", e, "Survey Remix:", "Survey Remix:Content", c58462jc.A0t(964289556));
                this.A00.A00("remix_invalid_survey_content");
            }
        }
        C4GG c4ggA0T2 = AbstractC36440HSv.A0T(c58462jc, I8F.class, -316273608, -1548508359);
        while (c4ggA0T2.hasNext()) {
            String strA0k = ((HT4) ((L0T) c4ggA0T2.next())).A0k();
            if (Platform.stringIsNullOrEmpty(strA0k)) {
                this.A00.A00("remix_invalid_survey_content");
                if (this.A04) {
                    throw AnonymousClass001.A0L("Survey Remix:Selected Option Code is Invalid");
                }
            }
            JS4 js4 = new JS4();
            js4.A00 = i;
            js4.A01 = strA0k;
            js4.A02 = strA0k;
            builderA0x.add((Object) js4);
            i++;
        }
        this.A03 = builderA0x.build();
        this.A02 = builderA0x2.build();
        Integer numA10 = AbstractC93734aB.A10();
        Integer numValueOf = Integer.valueOf(A04().size());
        Range range = Range.A00;
        Range range2 = new Range(new Cut.BelowValue(numA10), new Cut.BelowValue(numValueOf));
        DiscreteDomain$IntegerDomain discreteDomain$IntegerDomain = DiscreteDomain$IntegerDomain.A00;
        ContiguousSet contiguousSetA0F = ContiguousSet.A0F(discreteDomain$IntegerDomain, range2);
        ContiguousSet contiguousSetA0F2 = ContiguousSet.A0F(discreteDomain$IntegerDomain, new Range(new Cut.BelowValue(numA10), new Cut.BelowValue(Integer.valueOf(A03().size()))));
        ArrayTable arrayTable = new ArrayTable();
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Iterable) contiguousSetA0F);
        arrayTable.rowList = immutableListCopyOf;
        ImmutableList immutableListCopyOf2 = ImmutableList.copyOf((Iterable) contiguousSetA0F2);
        arrayTable.columnList = immutableListCopyOf2;
        Preconditions.checkArgument(AnonymousClass001.A1P(immutableListCopyOf.isEmpty() ? 1 : 0, immutableListCopyOf2.isEmpty() ? 1 : 0));
        ImmutableMap.Builder builder = new ImmutableMap.Builder(immutableListCopyOf.size());
        Iterator<E> it = immutableListCopyOf.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            builder.put(it.next(), Integer.valueOf(i2));
            i2++;
        }
        arrayTable.rowKeyToIndex = builder.buildOrThrow();
        ImmutableMap.Builder builder2 = new ImmutableMap.Builder(immutableListCopyOf2.size());
        Iterator<E> it2 = immutableListCopyOf2.iterator();
        int i3 = 0;
        while (it2.hasNext()) {
            builder2.put(it2.next(), Integer.valueOf(i3));
            i3++;
        }
        arrayTable.columnKeyToIndex = builder2.buildOrThrow();
        int size = immutableListCopyOf.size();
        int size2 = immutableListCopyOf2.size();
        int[] iArrA1Z = AbstractC36435HSq.A1Z();
        iArrA1Z[1] = size2;
        iArrA1Z[0] = size;
        Object[][] objArr = (Object[][]) Array.newInstance((Class<?>) Object.class, iArrA1Z);
        arrayTable.array = objArr;
        for (Object[] objArr2 : objArr) {
            Arrays.fill(objArr2, (Object) null);
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = arrayTable;
    }

    @Override // p000X.AbstractC39072Ifi
    public boolean A02() {
        return (((AbstractC39072Ifi) this).A01 ^ true) || A05().size() == this.A03.size();
    }

    public ImmutableList A03() {
        if (!(this instanceof C39068Ife)) {
            return ImmutableList.copyOf((Collection) this.A02);
        }
        JS4 js4 = new JS4();
        js4.A00 = 0;
        js4.A01 = "Yes";
        js4.A02 = "Yes";
        return ImmutableList.m411of((Object) js4);
    }

    public ImmutableList A04() {
        return ImmutableList.copyOf((Collection) (this instanceof C39068Ife ? this.A02 : this.A03));
    }

    public ImmutableList A05() {
        ArrayTable arrayTable = this.A01;
        Set c43281KcB = ((AbstractC41802Jnr) arrayTable).A00;
        if (c43281KcB == null) {
            c43281KcB = new C43281KcB(arrayTable);
            ((AbstractC41802Jnr) arrayTable).A00 = c43281KcB;
        }
        return ImmutableList.copyOf(AbstractC53412Zr.A01(new KJ7(this, 15), AbstractC53412Zr.A00(new KJ8(this, 0), c43281KcB)));
    }

    public void A06(int i, int i2) {
        if (i2 >= A03().size() || i2 < 0 || i >= A04().size() || i < 0) {
            this.A00.A00("remix_survey_option_selection_failure");
            if (this.A04) {
                throw AnonymousClass001.A0L("Survey Remix:Selected Option Codes is Invalid");
            }
            return;
        }
        ArrayTable arrayTable = this.A01;
        Integer numValueOf = Integer.valueOf(i);
        Boolean bool = (Boolean) arrayTable.A02(numValueOf, Integer.valueOf(i2));
        boolean z = true;
        if (bool != null && bool.booleanValue()) {
            if (A03().size() != 1) {
                return;
            } else {
                z = false;
            }
        }
        for (int i3 = 0; i3 < A03().size(); i3++) {
            Integer numValueOf2 = Integer.valueOf(i3);
            boolean z2 = false;
            if (i2 == i3) {
                z2 = z;
            }
            arrayTable.A03(numValueOf, numValueOf2, Boolean.valueOf(z2));
        }
    }
}
