package com.facebook.mig.scheme.schemes.delegating;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.TritanopiaColorScheme;
import com.facebook.orca.R$style.C01942;
import dalvik.annotation.optimization.NeverInline;
import p000X.AbstractC26697Ci5;
import p000X.C24750yX;
import p000X.C33331bj;
import p000X.L8J;
import p000X.U9Q;

/* loaded from: classes3.dex */
public class DelegatingMigColorScheme implements MigColorScheme {
    public static final Parcelable.Creator CREATOR = new L8J(13);
    public final MigColorScheme A00;

    @NeverInline
    public DelegatingMigColorScheme(MigColorScheme migColorScheme) {
        C24750yX.A0G(migColorScheme, 1);
        this.A00 = migColorScheme;
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int AWr() {
        return this.A00.AWr();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int AWt() {
        return this.A00.AWt();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int AXM() {
        return this instanceof TritanopiaColorScheme ? AbstractC26697Ci5.A00 : this.A00.AXM();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int AXN() {
        if (this instanceof TritanopiaColorScheme) {
            return -12546669;
        }
        return this.A00.AXN();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int AXW() {
        return this.A00.AXW();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int AYk() {
        return this.A00.AYk();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int Ab7() {
        return this.A00.Ab7();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int AbC() {
        return this.A00.AbC();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int AbD() {
        return this.A00.AbD();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int AbE() {
        return this.A00.AbE();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int AbF() {
        return this.A00.AbF();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int AbG() {
        return this.A00.AbG();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int AbH() {
        return this.A00.AbH();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int Abd() {
        return this.A00.Abd();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int Abe() {
        return this.A00.Abe();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int Abf() {
        return this.A00.Abf();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int Abg() {
        return this.A00.Abg();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int Abh() {
        return this.A00.Abh();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int Abi() {
        return this.A00.Abi();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int Ac0() {
        return this.A00.Ac0();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int AcM() {
        return this.A00.AcM();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int AcW() {
        return this.A00.AcW();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int AeB() {
        return this.A00.AeB();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int AfC() {
        return this.A00.AfC();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int Agg() {
        return this.A00.Agg();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int Aiv() {
        return this.A00.Aiv();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int Aiw() {
        return this.A00.Aiw();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int Aix() {
        return this.A00.Aix();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int Aiy() {
        return this.A00.Aiy();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int Aiz() {
        return this.A00.Aiz();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int Aj0() {
        return this.A00.Aj0();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int Aj1() {
        return this.A00.Aj1();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int Aj2() {
        return this.A00.Aj2();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int Aj3() {
        return this.A00.Aj3();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int Aj9() {
        return this.A00.Aj9();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int AjM() {
        return this.A00.AjM();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int AjU() {
        return this.A00.AjU();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int Ajk() {
        return this.A00.Ajk();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int Ajl() {
        return this.A00.Ajl();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int Ajy() {
        return this.A00.Ajy();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int Ak5() {
        return this.A00.Ak5();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int Ak6() {
        return this.A00.Ak6();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int Ak7() {
        return this.A00.Ak7();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int Ak8() {
        return this.A00.Ak8();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int AlQ(Integer num) {
        return this.A00.AlQ(num);
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int AlR() {
        return this.A00.AlR();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int AlZ() {
        return this.A00.AlZ();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int Amk() {
        return this.A00.Amk();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int Aoq() {
        return this.A00.Aoq();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int Ap2() {
        return this.A00.Ap2();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int Ap3() {
        return this.A00.Ap3();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int Ap4() {
        return this.A00.Ap4();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int Ap5() {
        return this.A00.Ap5();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int AqZ() {
        return this.A00.AqZ();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int Aqa() {
        return this.A00.Aqa();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int Aqs() {
        return this.A00.Aqs();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int Arn() {
        return this.A00.Arn();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int Arx() {
        return this.A00.Arx();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int Ask() {
        return this.A00.Ask();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int AvD() {
        return this.A00.AvD();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int Aw7() {
        return this.A00.Aw7();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int Aw9() {
        return this.A00.Aw9();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int AwF() {
        return this.A00.AwF();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int Axd() {
        return this.A00.Axd();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int Az7() {
        return this.A00.Az7();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int B0M() {
        return this.A00.B0M();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int B1d() {
        return this.A00.B1d();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int B2i() {
        return this.A00.B2i();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int B2r() {
        return this.A00.B2r();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int B3P() {
        return this.A00.B3P();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int B3Y() {
        return this.A00.B3Y();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int B54() {
        return this.A00.B54();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int B5o() {
        return this.A00.B5o();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int B7K() {
        return this.A00.B7K();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int B7L() {
        return this.A00.B7L();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int B7M() {
        return this.A00.B7M();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int B7N() {
        return this.A00.B7N();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int B7P() {
        return this.A00.B7P();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int B7S() {
        return this.A00.B7S();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int B7T() {
        return this.A00.B7T();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int B7V() {
        return this.A00.B7V();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int B8D() {
        return this.A00.B8D();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int B97() {
        return this.A00.B97();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int B98() {
        return this.A00.B98();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int BB8() {
        return this.A00.BB8();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int BB9() {
        if (this instanceof TritanopiaColorScheme) {
            return -4406590;
        }
        return this.A00.BB9();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int BBA() {
        if (this instanceof TritanopiaColorScheme) {
            return -14888500;
        }
        return this.A00.BBA();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int BCC() {
        return this.A00.BCC();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int BCJ() {
        return this.A00.BCJ();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int BCK() {
        return this.A00.BCK();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int BCL() {
        return this.A00.BCL();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int BCO() {
        return this.A00.BCO();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int BCP() {
        return this.A00.BCP();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int BCT() {
        return this.A00.BCT();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int BCi() {
        return this.A00.BCi();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int BCj() {
        return this.A00.BCj();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int BCk() {
        return this.A00.BCk();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int BEO() {
        return this.A00.BEO();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int BFb() {
        return this.A00.BFb();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int BGL() {
        return this.A00.BGL();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int BHB() {
        return this.A00.BHB();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int BIN() {
        return this.A00.BIN();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int BIm() {
        return this.A00.BIm();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int BIn() {
        return this.A00.BIn();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int BJP() {
        return this.A00.BJP();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int BJQ() {
        return this.A00.BJQ();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int BKh() {
        return this.A00.BKh();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int BKi() {
        return this.A00.BKi();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int BM0() {
        return this.A00.BM0();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int BMV() {
        return this instanceof TritanopiaColorScheme ? C01942._name_removed__res_0x7f1f021d : this.A00.BMV();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int BMz() {
        return this.A00.BMz();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int BOb() {
        return this.A00.BOb();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int BOc() {
        return this.A00.BOc();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int BOd() {
        return this.A00.BOd();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int BPB() {
        return this.A00.BPB();
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public int CsG(U9Q u9q) {
        C24750yX.A0G(u9q, 0);
        return this.A00.CsG(u9q);
    }

    @Override // com.facebook.mig.scheme.interfaces.MigColorScheme
    public Object CsK(C33331bj c33331bj) {
        C24750yX.A0G(c33331bj, 0);
        return this.A00.CsK(c33331bj);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeParcelable(this.A00, i);
    }
}
