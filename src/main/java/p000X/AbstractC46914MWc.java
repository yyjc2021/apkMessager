package p000X;

import com.facebook.fbservice.service.OperationResult;
import java.io.File;

/* renamed from: X.MWc, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC46914MWc {
    public String A00;

    public OperationResult A00(C1NL c1nl) {
        String string = c1nl.A00.getString("platform_delete_temp_files_params");
        C47962MrD c47962MrD = (C47962MrD) C273418w.A0D(((C46386LzE) this).A00);
        if (string == null) {
            throw AnonymousClass001.A0O();
        }
        File fileAZS = ((C46H) C273418w.A0D(c47962MrD.A00)).AZS(244082022);
        C0M4 c0m4 = c47962MrD.A01.A00;
        c0m4.get();
        File fileA0F = AnonymousClass001.A0F(fileAZS, string);
        c0m4.get();
        C0PT.A01(fileA0F);
        OperationResult operationResult = OperationResult.A00;
        C24750yX.A0C(operationResult);
        return operationResult;
    }
}
