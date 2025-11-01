package p000X;

import android.content.Intent;
import android.content.pm.PackageManager;
import redex.C$StoreFenceHelper;

/* renamed from: X.0Ck, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C07820Ck extends C0MV {
    @Override // p000X.C0MV
    public /* bridge */ /* synthetic */ AnonymousClass116 A00() {
        C0N9 c0n9 = this.A01;
        if (c0n9 != null) {
            final Intent intent = this.A00;
            if (intent != null) {
                final C072109v c072109v = (C072109v) c0n9;
                return new AnonymousClass116(intent, c072109v) { // from class: X.0Cx
                    public C0Cy A00 = null;
                    public final Intent A01;
                    public final C072109v A02;

                    @Override // p000X.AnonymousClass116
                    public boolean BcX() throws PackageManager.NameNotFoundException {
                        C0Cy c0CyA01 = this.A02.A01(this.A01.getPackage());
                        this.A00 = c0CyA01;
                        return C0Cy.PACKAGE_TRUSTED.equals(c0CyA01);
                    }

                    @Override // p000X.AnonymousClass116
                    public boolean BcY() throws PackageManager.NameNotFoundException {
                        C0Cy c0CyA01 = this.A02.A01(C072109v.A00(this.A01));
                        this.A00 = c0CyA01;
                        return C0Cy.PACKAGE_TRUSTED.equals(c0CyA01);
                    }

                    {
                        this.A02 = c072109v;
                        this.A01 = intent;
                    }

                    @Override // p000X.AnonymousClass116
                    public void DKJ() throws C11F {
                        if (BcX()) {
                            return;
                        }
                        C0Cy c0Cy = this.A00;
                        if (c0Cy == null) {
                            c0Cy = C0Cy.PROCESSOR_FAILED;
                        }
                        C11F c11f = new C11F(AbstractC10760Rg.A0Z("Invalid package ", this.A01.getPackage()));
                        c11f.mResult = c0Cy;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        throw c11f;
                    }
                };
            }
            C11M.A01(intent);
        } else {
            C11M.A01(c0n9);
        }
        throw C0RU.createAndThrow();
    }
}
