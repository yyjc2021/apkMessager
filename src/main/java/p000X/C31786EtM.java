package p000X;

import com.facebook.xapp.messaging.map.HeterogeneousMap;
import java.util.List;

/* renamed from: X.EtM, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31786EtM extends C0JW implements E92 {
    public C22571Anq A00;
    public BTR A01;
    public HeterogeneousMap A02;
    public String A03;
    public List A04;
    public boolean A05;

    @Override // p000X.E92
    public String BF6() {
        return this.A03;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C31786EtM) {
                C31786EtM c31786EtM = (C31786EtM) obj;
                if (!C24750yX.areEqual(this.A01, c31786EtM.A01) || !C24750yX.areEqual(this.A00, c31786EtM.A00) || !C24750yX.areEqual(this.A04, c31786EtM.A04) || this.A05 != c31786EtM.A05 || !C24750yX.areEqual(this.A02, c31786EtM.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A02, AbstractC56782gY.A01(AnonymousClass002.A03(this.A04, AnonymousClass002.A03(this.A00, C18N.A06(this.A01))), this.A05) * 31);
    }
}
