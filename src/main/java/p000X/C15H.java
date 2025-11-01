package p000X;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.15H, reason: invalid class name */
/* loaded from: classes.dex */
public final class C15H implements C15A {
    @Override // p000X.C15A
    public int BQ7(C262214g c262214g, DataOutputStream dataOutputStream) throws IOException {
        C262614k c262614k = c262214g.A00;
        C262514j c262514j = (C262514j) c262214g.A02;
        C262314h c262314h = (C262314h) c262214g.A01;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
        C11Y c11y = new C11Y();
        c11y.A02 = AnonymousClass001.A0u(15);
        c11y.A03 = (short) 0;
        c11y.A01 = null;
        c11y.A04 = new byte[10];
        c11y.A00 = byteArrayOutputStream;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C262414i c262414i = c262314h.A00;
        Integer num = C0RG.A00;
        C263214r c263214r = new C263214r();
        HashMap mapA0w = AnonymousClass001.A0w();
        c263214r.A01 = mapA0w;
        c263214r.A00 = num;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        mapA0w.put(AbstractC263014p.A0P, c262414i.A0C);
        mapA0w.put(AbstractC263014p.A0O, c262414i.A0J);
        mapA0w.put(AbstractC263014p.A01, c262414i.A08);
        mapA0w.put(AbstractC263014p.A09, c262414i.A0A);
        mapA0w.put(AbstractC263014p.A0L, Integer.valueOf(c262414i.A00));
        mapA0w.put(AbstractC263014p.A0J, c262414i.A04);
        mapA0w.put(AbstractC263014p.A0G, c262414i.A02);
        mapA0w.put(AbstractC263014p.A07, c262414i.A0H);
        mapA0w.put(AbstractC263014p.A0E, c262414i.A03);
        mapA0w.put(AbstractC263014p.A0I, c262414i.A07);
        mapA0w.put(AbstractC263014p.A0H, c262414i.A06);
        mapA0w.put(AbstractC263014p.A03, c262414i.A0B);
        mapA0w.put(AbstractC263014p.A02, null);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = c262414i.A0K.iterator();
        while (it.hasNext()) {
            Object obj = C0C5.A01.get(it.next());
            if (obj != null) {
                arrayListA0t.add(obj);
            }
        }
        mapA0w.put(AbstractC263014p.A0N, arrayListA0t);
        mapA0w.put(AbstractC263014p.A05, c262414i.A0E);
        C11Z c11z = AbstractC263014p.A00;
        String str = c262414i.A0D;
        mapA0w.put(c11z, str == null ? null : Long.valueOf(Long.parseLong(str)));
        mapA0w.put(AbstractC263014p.A0K, null);
        mapA0w.put(AbstractC263014p.A06, null);
        mapA0w.put(AbstractC263014p.A0M, c262414i.A0G);
        mapA0w.put(AbstractC263014p.A08, c262414i.A0I);
        mapA0w.put(AbstractC263014p.A04, c262414i.A05);
        mapA0w.put(AbstractC263014p.A0F, c262414i.A09);
        Integer num2 = C0RG.A0Y;
        C263214r c263214r2 = new C263214r();
        HashMap mapA0w2 = AnonymousClass001.A0w();
        c263214r2.A01 = mapA0w2;
        c263214r2.A00 = num2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        mapA0w2.put(AbstractC263014p.A0R, c262314h.A01);
        mapA0w2.put(AbstractC263014p.A0a, c262314h.A05);
        mapA0w2.put(AbstractC263014p.A0Z, c262314h.A04);
        mapA0w2.put(AbstractC263014p.A0S, c263214r);
        mapA0w2.put(AbstractC263014p.A0V, c262314h.A02);
        mapA0w2.put(AbstractC263014p.A0U, null);
        mapA0w2.put(AbstractC263014p.A0X, null);
        mapA0w2.put(AbstractC263014p.A0T, null);
        mapA0w2.put(AbstractC263014p.A0b, null);
        mapA0w2.put(AbstractC263014p.A0Q, c262414i.A0L);
        mapA0w2.put(AbstractC263014p.A0Y, null);
        String str2 = c262314h.A03;
        if (str2 != null) {
            Integer num3 = C0RG.A0j;
            C263214r c263214r3 = new C263214r();
            HashMap mapA0w3 = AnonymousClass001.A0w();
            c263214r3.A01 = mapA0w3;
            c263214r3.A00 = num3;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            mapA0w3.put(AbstractC263014p.A0p, str2);
            mapA0w3.put(AbstractC263014p.A0q, 0);
            mapA0w3.put(AbstractC263014p.A0o, null);
            mapA0w2.put(AbstractC263014p.A0W, c263214r3);
        }
        c263214r2.A07(c11y);
        byte[] bArrA00 = AbstractC12580aL.A00(byteArrayOutputStream.toByteArray());
        int length = bArrA00.length;
        int i = length + 12;
        dataOutputStream.writeByte(AnonymousClass159.A01(c262614k));
        int iA02 = 1 + AnonymousClass159.A02(dataOutputStream, i);
        dataOutputStream.writeByte(0);
        dataOutputStream.writeByte(6);
        dataOutputStream.writeByte(77);
        dataOutputStream.writeByte(81);
        dataOutputStream.writeByte(84);
        dataOutputStream.writeByte(84);
        dataOutputStream.writeByte(111);
        dataOutputStream.writeByte(84);
        dataOutputStream.write(c262514j.A01);
        dataOutputStream.write(AnonymousClass159.A00(c262514j));
        dataOutputStream.writeShort(c262514j.A00);
        dataOutputStream.write(bArrA00, 0, length);
        dataOutputStream.flush();
        return iA02 + i;
    }

    @Override // p000X.C15A
    public byte[] AIT(Boolean bool, Integer num, String str, List list, List list2) {
        return null;
    }
}
