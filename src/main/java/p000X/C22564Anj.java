package p000X;

import com.facebook.msys.mca.MailboxCallback;
import com.facebook.orca.mca.MailboxOrcaJNI;
import com.facebook.simplejni.NativeHolder;
import java.util.Map;

/* renamed from: X.Anj, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22564Anj implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ C1070751e A03;
    public final /* synthetic */ C22562Anh A04;
    public final /* synthetic */ C37771kB A05;
    public final /* synthetic */ Number A06;
    public final /* synthetic */ Map A07;

    public C22564Anj(C1070751e c1070751e, C22562Anh c22562Anh, C37771kB c37771kB, Number number, Map map, int i, int i2, long j) {
        this.A05 = c37771kB;
        this.A01 = i;
        this.A00 = i2;
        this.A02 = j;
        this.A06 = number;
        this.A07 = map;
        this.A04 = c22562Anh;
        this.A03 = c1070751e;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        AbstractC1070851f.A06(this.A01);
        NativeHolder nativeHolder = (NativeHolder) MailboxOrcaJNI.dispatchOIJOOOOZ(0, this.A00, this.A02, obj, this.A06, this.A07, C22388Ako.A00(this, 148), true);
        C1070751e c1070751e = this.A03;
        C22562Anh c22562Anh = this.A04;
        c22562Anh.A01(nativeHolder);
        c1070751e.setResult(c22562Anh);
    }
}
