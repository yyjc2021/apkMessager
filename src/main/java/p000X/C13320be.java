package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.0be, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C13320be extends C13160bO {
    public static C13320be A0F;
    public int A00;
    public int A01;
    public int A02;
    public long A03;
    public long A04;
    public long A05;
    public Integer A06;
    public Integer A07;
    public Integer A08;
    public Thread A09;
    public List A0A;
    public boolean A0B;
    public boolean A0C;
    public final C13330bf A0D;
    public final short[] A0E;

    public C13320be(C13330bf c13330bf) {
        this(0);
        this.A0C = false;
        this.A0B = false;
        Integer num = C0RG.A00;
        this.A06 = num;
        this.A07 = num;
        this.A01 = 0;
        this.A0E = new short[3];
        this.A08 = num;
        this.A0D = c13330bf;
    }

    public String A06() {
        if (super.A0A) {
            return "nativePollOnce";
        }
        Class cls = super.A07;
        if (cls != null) {
            return cls.getName();
        }
        Class cls2 = super.A09;
        if (cls2 == null) {
            return XplatRemoteAsset.UNKNOWN;
        }
        String strA0h = AbstractC10760Rg.A0h(cls2.getName(), "/", super.A00);
        Class cls3 = super.A08;
        return cls3 != null ? AbstractC10760Rg.A0k(strA0h, "/", cls3.getName()) : strA0h;
    }

    public void A07() {
        int i = this.A01 - 1;
        this.A01 = i;
        if (i <= 0) {
            A03();
            this.A04 = -1L;
            this.A03 = -1L;
            this.A00 = 0;
            this.A02 = 0;
            this.A01 = 0;
            this.A05 = -1L;
            this.A09 = null;
            this.A0B = false;
            this.A0C = false;
            Integer num = C0RG.A00;
            this.A06 = num;
            this.A07 = num;
            List list = this.A0A;
            if (list != null) {
                list.clear();
            }
            this.A08 = num;
            C13330bf c13330bf = this.A0D;
            if (c13330bf != null) {
                AtomicInteger atomicInteger = c13330bf.A02;
                if (atomicInteger.get() < C13330bf.A03) {
                    LinkedList linkedList = c13330bf.A01;
                    synchronized (linkedList) {
                        linkedList.addLast(this);
                        atomicInteger.set(linkedList.size());
                    }
                }
            }
        }
    }

    public void A08(Integer num) {
        Integer num2;
        Integer num3;
        Integer num4 = C0RG.A0N;
        if (num != num4 && num != (num2 = C0RG.A0C) && num != (num3 = C0RG.A0Y)) {
            Integer num5 = this.A08;
            if (num5 == num4 || num5 == num2 || num5 == num3) {
                A07();
            }
        } else if (this.A08 == C0RG.A00) {
            this.A01++;
        }
        this.A08 = num;
    }

    public C13320be(int i) {
        this.A02 = 0;
        this.A00 = 0;
        this.A04 = -1L;
        this.A03 = -1L;
    }

    public C13320be() {
        this(0);
        this.A0C = false;
        this.A0B = false;
        Integer num = C0RG.A00;
        this.A06 = num;
        this.A07 = num;
        this.A01 = 0;
        this.A0E = new short[3];
        this.A08 = num;
        this.A0D = null;
    }
}
