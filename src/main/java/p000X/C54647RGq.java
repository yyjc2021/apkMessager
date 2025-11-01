package p000X;

import android.view.MotionEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.RGq */
/* loaded from: classes10.dex */
public final class C54647RGq implements InterfaceC56195Rxv {
    public float A00;
    public float A01;
    public long A02;
    public long A03;
    public long A04;
    public long A05;
    public MotionEvent A06;
    public QIW A07;
    public QIY A08;
    public Piu A09;
    public Piu A0A;
    public C0Js A0B;
    public InterfaceC56195Rxv A0C;
    public Long A0D;
    public String A0E;
    public String A0F;
    public String A0G;
    public String A0H;
    public List A0I;
    public List A0J;
    public List A0K;
    public List A0L;
    public List A0M;
    public Map A0N;
    public boolean A0O;

    @Override // p000X.InterfaceC873144l
    public String Aif() {
        return this.A0F;
    }

    @Override // p000X.InterfaceC873144l
    public String Aug() {
        return this.A0G;
    }

    @Override // p000X.InterfaceC56195Rxv
    public ArrayList BLq() {
        List list = this.A0K;
        ArrayList arrayListA19 = AbstractC44812L6r.A19(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayListA19.add(((C53566QOi) it.next()).A0A);
        }
        return arrayListA19;
    }
}
