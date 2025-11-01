package p000X;

import android.content.ContentValues;
import android.database.Cursor;
import java.io.IOException;
import redex.C$StoreFenceHelper;

/* renamed from: X.Nd8 */
/* loaded from: classes9.dex */
public final class C48907Nd8 implements InterfaceC165557oC {
    public InterfaceC165557oC A00;

    @Override // p000X.InterfaceC165557oC
    public void ABP() {
        this.A00.ABP();
    }

    @Override // p000X.InterfaceC165557oC
    public void ABQ() throws Exception {
        try {
            new C50368OOe(this, 32).invoke();
        } catch (Exception e) {
            throw e;
        }
    }

    @Override // p000X.InterfaceC165557oC
    public void ABR() {
        this.A00.ABR();
    }

    @Override // p000X.InterfaceC165557oC
    public InterfaceC165227nZ AH5(String str) throws Exception {
        C24750yX.A0G(str, 0);
        try {
            InterfaceC165227nZ interfaceC165227nZ = (InterfaceC165227nZ) new C43369KeH(str, this, 0).invoke();
            C24750yX.A0G(interfaceC165227nZ, 1);
            C48911NdC c48911NdC = new C48911NdC();
            c48911NdC.A00 = interfaceC165227nZ;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c48911NdC;
        } catch (Exception e) {
            throw e;
        }
    }

    @Override // p000X.InterfaceC165557oC
    public void ARY() {
        this.A00.ARY();
    }

    @Override // p000X.InterfaceC165557oC
    public void ASS(String str) throws Exception {
        C24750yX.A0G(str, 0);
        try {
            new C43369KeH(str, this, 1).invoke();
        } catch (Exception e) {
            throw e;
        }
    }

    @Override // p000X.InterfaceC165557oC
    public void AST(Object[] objArr) {
        C24750yX.A0G(objArr, 1);
        this.A00.AST(objArr);
    }

    @Override // p000X.InterfaceC165557oC
    public boolean BSy() {
        return this.A00.BSy();
    }

    @Override // p000X.InterfaceC165557oC
    public boolean Bcj() {
        return this.A00.Bcj();
    }

    @Override // p000X.InterfaceC165557oC
    public Cursor CkJ(InterfaceC163417kQ interfaceC163417kQ) {
        return this.A00.CkJ(interfaceC163417kQ);
    }

    @Override // p000X.InterfaceC165557oC
    public Cursor CkK(String str) throws Exception {
        C24750yX.A0G(str, 0);
        try {
            return (Cursor) new C43369KeH(str, this, 2).invoke();
        } catch (Exception e) {
            throw e;
        }
    }

    @Override // p000X.InterfaceC165557oC
    public void D5i() {
        this.A00.D5i();
    }

    @Override // p000X.InterfaceC165557oC
    public int DHS(ContentValues contentValues, Object[] objArr) {
        C24750yX.A0G(contentValues, 2);
        return this.A00.DHS(contentValues, objArr);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.A00.close();
    }

    @Override // p000X.InterfaceC165557oC
    public boolean isOpen() {
        return this.A00.isOpen();
    }
}
