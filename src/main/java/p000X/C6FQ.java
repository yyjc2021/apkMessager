package p000X;

import android.net.Uri;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.List;

/* renamed from: X.6FQ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6FQ extends AbstractC187598s8 {
    public int A00;
    public Uri A01;
    public C186328po A02;
    public BTI A03;
    public InterfaceC1519178w A04;
    public C139816gW A05;
    public InterfaceC22064Af0 A06;
    public Integer A07;
    public Integer A08;
    public Integer A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public String A0F;
    public List A0G;

    public C6FQ(C113955Wf c113955Wf) {
        super(c113955Wf);
        this.A09 = 0;
        this.A0F = "";
        this.A0E = "";
        this.A0D = "";
        this.A04 = C6FS.A1W;
        this.A0G = C17700kr.A00;
        this.A0C = "";
        this.A0B = "";
        this.A09 = c113955Wf.A09;
        this.A0F = c113955Wf.A0F;
        this.A06 = c113955Wf.A06;
        this.A01 = c113955Wf.A01;
        this.A0E = c113955Wf.A0E;
        this.A0D = c113955Wf.A0D;
        this.A04 = c113955Wf.A04;
        this.A0G = c113955Wf.A0G;
        this.A0C = c113955Wf.A0C;
        this.A0B = c113955Wf.A0B;
        this.A00 = c113955Wf.A00;
        this.A05 = c113955Wf.A05;
        this.A03 = c113955Wf.A03;
        this.A0A = c113955Wf.A0A;
        this.A02 = c113955Wf.A02;
        this.A08 = c113955Wf.A08;
        this.A07 = c113955Wf.A07;
    }

    @Override // p000X.AbstractC187598s8
    public /* bridge */ /* synthetic */ InterfaceC164647mX A00() {
        return new C113955Wf(this);
    }

    public final void A05(List list) {
        C24750yX.A0G(list, 0);
        this.A0G = ImmutableList.copyOf((Collection) list);
    }

    public C6FQ() {
        this.A09 = 0;
        this.A0F = "";
        this.A0E = "";
        this.A0D = "";
        this.A04 = C6FS.A1W;
        this.A0G = C17700kr.A00;
        this.A0C = "";
        this.A0B = "";
        super.A0F = true;
    }
}
