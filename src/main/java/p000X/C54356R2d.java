package p000X;

import com.facebook.videolite.transcoder.base.composition.MediaEffect;
import java.util.HashMap;
import java.util.Iterator;
import java.util.TreeMap;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.R2d, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54356R2d implements InterfaceC55629Rlr {
    public QFP A00;
    public HashMap A01;

    /* JADX WARN: Removed duplicated region for block: B:13:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A00(MediaEffect mediaEffect, String str, Function0 function0) {
        TreeMap treeMap;
        int iA02;
        C51764P1g c51764P1gA01;
        TreeMap treeMap2;
        if (mediaEffect == null || (treeMap = mediaEffect.A01) == null || treeMap.isEmpty()) {
            A01(str);
            return;
        }
        InterfaceC55908RsA interfaceC55908RsA = (InterfaceC55908RsA) function0.invoke();
        QFP qfp = this.A00;
        C18P.A1I(interfaceC55908RsA, qfp);
        C54357R2e c54357R2e = new C54357R2e();
        c54357R2e.A01 = interfaceC55908RsA;
        c54357R2e.A00 = qfp;
        HashMap mapA0w = AnonymousClass001.A0w();
        c54357R2e.A02 = mapA0w;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        mapA0w.clear();
        c54357R2e.A01.CAq();
        C51764P1g c51764P1gA012 = mediaEffect.A01();
        int i = 0;
        if (c51764P1gA012 != null) {
            iA02 = (int) c51764P1gA012.A02(TimeUnit.MILLISECONDS);
            if (iA02 >= 0) {
            }
            c51764P1gA01 = mediaEffect.A01();
            if (c51764P1gA01 != null) {
                c51764P1gA01.A00(TimeUnit.MILLISECONDS);
            }
            treeMap2 = mediaEffect.A01;
            C24750yX.A0C(treeMap2);
            if (!treeMap2.isEmpty()) {
                InterfaceC55908RsA interfaceC55908RsA2 = c54357R2e.A01;
                TreeMap treeMap3 = mediaEffect.A01;
                C24750yX.A0C(treeMap3);
                interfaceC55908RsA2.DIK(c54357R2e, treeMap3, i);
            }
            this.A01.put(str, c54357R2e);
        }
        iA02 = 0;
        i = iA02;
        c51764P1gA01 = mediaEffect.A01();
        if (c51764P1gA01 != null) {
        }
        treeMap2 = mediaEffect.A01;
        C24750yX.A0C(treeMap2);
        if (!treeMap2.isEmpty()) {
        }
        this.A01.put(str, c54357R2e);
    }

    public final void A01(String str) {
        C54357R2e c54357R2e = (C54357R2e) this.A01.remove(str);
        if (c54357R2e != null) {
            c54357R2e.A02.clear();
            c54357R2e.A01.CAq();
        }
    }

    @Override // p000X.InterfaceC55629Rlr
    public void DHq(Long l) {
        Iterator itA1D = AbstractC50864Ofz.A1D(this.A01);
        while (itA1D.hasNext()) {
            ((InterfaceC55629Rlr) itA1D.next()).DHq(l);
        }
    }
}
