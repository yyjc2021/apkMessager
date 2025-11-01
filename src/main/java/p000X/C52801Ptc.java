package p000X;

import android.graphics.RectF;
import com.facebook.smartcapture.capture.SelfieEvidence;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.PriorityQueue;

/* renamed from: X.Ptc, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52801Ptc {
    public int A00;
    public long A01;
    public long A02;
    public RectF A03;
    public C51407Osf A04;
    public SelfieEvidence A05;
    public C52457Pnh A06;
    public QPL A07;
    public ImmutableList A08;
    public Integer A09;
    public Integer A0A;
    public String A0B;
    public String A0C;
    public boolean A0D;
    public boolean A0E;

    public void A00() {
        String str = this.A0B;
        if (str != null) {
            C53959Qjv.A01(str);
        }
        this.A0D = false;
        String str2 = this.A0C;
        if (str2 != null) {
            C53959Qjv.A01(str2);
        }
        this.A0E = false;
        C52457Pnh c52457Pnh = this.A06;
        PriorityQueue priorityQueue = c52457Pnh.A01;
        Iterator itA0z = C18N.A0z(priorityQueue);
        while (itA0z.hasNext()) {
            c52457Pnh.A00.add(((C52456Png) itA0z.next()).A01);
        }
        priorityQueue.clear();
        Iterator it = c52457Pnh.A00.iterator();
        while (it.hasNext()) {
            C53959Qjv.A01(AnonymousClass001.A0h(it));
        }
    }
}
