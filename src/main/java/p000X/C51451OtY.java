package p000X;

import androidx.media3.common.Timeline;
import com.google.common.collect.CompactHashMap;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.MultimapBuilder$ArrayListSupplier;
import com.google.common.collect.Multimaps$CustomListMultimap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.OtY */
/* loaded from: classes10.dex */
public final class C51451OtY extends AbstractC51021Oif {
    public static final C6LV A09;
    public int A00;
    public C52133Pch A01;
    public long[][] A02;
    public final InterfaceC55603RlQ A03;
    public final C4G6 A04;
    public final ArrayList A05;
    public final Map A06;
    public final Timeline[] A07;
    public final InterfaceC56006RuA[] A08;

    static {
        C6LX c6lx = new C6LX();
        c6lx.A01("MergingMediaSource");
        A09 = c6lx.A00();
    }

    public C51451OtY(InterfaceC56006RuA... interfaceC56006RuAArr) {
        C54280Qza c54280Qza = new C54280Qza();
        this.A08 = interfaceC56006RuAArr;
        this.A03 = c54280Qza;
        this.A05 = AnonymousClass001.A0v(Arrays.asList(interfaceC56006RuAArr));
        this.A00 = -1;
        this.A07 = new Timeline[interfaceC56006RuAArr.length];
        this.A02 = new long[0][];
        this.A06 = AnonymousClass001.A0w();
        CompactHashMap compactHashMap = new CompactHashMap(8);
        MultimapBuilder$ArrayListSupplier multimapBuilder$ArrayListSupplier = new MultimapBuilder$ArrayListSupplier();
        multimapBuilder$ArrayListSupplier.expectedValuesPerKey = 2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A04 = new Multimaps$CustomListMultimap(multimapBuilder$ArrayListSupplier, compactHashMap);
    }

    @Override // p000X.AbstractC51021Oif, p000X.AbstractC51019Oid
    public void A0B() {
        super.A0B();
        Arrays.fill(this.A07, (Object) null);
        this.A00 = -1;
        this.A01 = null;
        ArrayList arrayList = this.A05;
        arrayList.clear();
        Collections.addAll(arrayList, this.A08);
    }

    @Override // p000X.AbstractC51021Oif, p000X.AbstractC51019Oid
    public void A0C(InterfaceC55897Rrz interfaceC55897Rrz) {
        super.A0C(interfaceC55897Rrz);
        int i = 0;
        while (true) {
            InterfaceC56006RuA[] interfaceC56006RuAArr = this.A08;
            if (i >= interfaceC56006RuAArr.length) {
                return;
            }
            A0F(interfaceC56006RuAArr[i], Integer.valueOf(i));
            i++;
        }
    }

    @Override // p000X.InterfaceC56006RuA
    public InterfaceC165217nY ALM(C132726Lz c132726Lz, InterfaceC163387kN interfaceC163387kN, long j) {
        InterfaceC56006RuA[] interfaceC56006RuAArr = this.A08;
        int length = interfaceC56006RuAArr.length;
        InterfaceC165217nY[] interfaceC165217nYArr = new InterfaceC165217nY[length];
        Timeline[] timelineArr = this.A07;
        int iA06 = timelineArr[0].A06(c132726Lz.A04);
        for (int i = 0; i < length; i++) {
            interfaceC165217nYArr[i] = interfaceC56006RuAArr[i].ALM(c132726Lz.A01(timelineArr[i].A0C(iA06)), interfaceC163387kN, j - this.A02[iA06][i]);
        }
        InterfaceC55603RlQ interfaceC55603RlQ = this.A03;
        long[] jArr = this.A02[iA06];
        C54286Qzg c54286Qzg = new C54286Qzg();
        c54286Qzg.A00 = interfaceC55603RlQ;
        c54286Qzg.A07 = interfaceC165217nYArr;
        c54286Qzg.A03 = AnonymousClass001.A0t();
        c54286Qzg.A04 = AnonymousClass001.A0w();
        c54286Qzg.A02 = AbstractC116625dy.A02(EnumC116615dx.A0X) ? new C54299Qzt(ImmutableList.m410of(), ImmutableList.m410of()) : interfaceC55603RlQ.AJl(new InterfaceC55948Rt3[0]);
        c54286Qzg.A05 = new IdentityHashMap();
        c54286Qzg.A06 = new InterfaceC165217nY[0];
        for (int i2 = 0; i2 < length; i2++) {
            long j2 = jArr[i2];
            if (j2 != 0) {
                InterfaceC165217nY[] interfaceC165217nYArr2 = c54286Qzg.A07;
                InterfaceC165217nY interfaceC165217nY = interfaceC165217nYArr[i2];
                C54285Qzf c54285Qzf = new C54285Qzf();
                c54285Qzf.A02 = interfaceC165217nY;
                c54285Qzf.A00 = j2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                interfaceC165217nYArr2[i2] = c54285Qzf;
            }
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c54286Qzg;
    }

    @Override // p000X.InterfaceC56006RuA
    public C6LV AyV() {
        InterfaceC56006RuA[] interfaceC56006RuAArr = this.A08;
        return interfaceC56006RuAArr.length > 0 ? interfaceC56006RuAArr[0].AyV() : A09;
    }

    @Override // p000X.AbstractC51021Oif, p000X.InterfaceC56006RuA
    public void Bjk() throws C52133Pch {
        C52133Pch c52133Pch = this.A01;
        if (c52133Pch != null) {
            throw c52133Pch;
        }
        super.Bjk();
    }

    @Override // p000X.InterfaceC56006RuA
    public void Cmz(InterfaceC165217nY interfaceC165217nY) {
        C54286Qzg c54286Qzg = (C54286Qzg) interfaceC165217nY;
        int i = 0;
        while (true) {
            InterfaceC56006RuA[] interfaceC56006RuAArr = this.A08;
            if (i >= interfaceC56006RuAArr.length) {
                return;
            }
            InterfaceC56006RuA interfaceC56006RuA = interfaceC56006RuAArr[i];
            InterfaceC165217nY interfaceC165217nY2 = c54286Qzg.A07[i];
            if (interfaceC165217nY2 instanceof C54285Qzf) {
                interfaceC165217nY2 = ((C54285Qzf) interfaceC165217nY2).A02;
            }
            interfaceC56006RuA.Cmz(interfaceC165217nY2);
            i++;
        }
    }
}
