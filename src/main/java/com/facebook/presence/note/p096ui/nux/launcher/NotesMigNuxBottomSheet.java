package com.facebook.presence.note.p096ui.nux.launcher;

import android.os.Bundle;
import com.facebook.mig.nux.MigNuxBottomSheet;
import java.io.Serializable;
import p000X.AbstractC27649CzK;
import p000X.AbstractC29061Hl;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.CLO;
import p000X.CWO;

/* loaded from: classes6.dex */
public final class NotesMigNuxBottomSheet extends MigNuxBottomSheet {
    public AbstractC27649CzK A00;
    public CLO A01;
    public CWO A02;

    @Override // com.facebook.mig.nux.MigNuxBottomSheet, com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        String str;
        int iA02 = C0DX.A02(-435501666);
        super.onCreate(bundle);
        this.A02 = (CWO) AbstractC29061Hl.A06(C18P.A0L(this), 99695);
        Serializable serializable = requireArguments().getSerializable("arg_nux_type");
        C24750yX.A0K(serializable, "null cannot be cast to non-null type com.facebook.presence.note.ui.nux.model.NuxType");
        CLO clo = (CLO) serializable;
        this.A01 = clo;
        CWO cwo = this.A02;
        if (cwo == null) {
            str = "contentFactory";
        } else {
            if (clo != null) {
                AbstractC27649CzK abstractC27649CzKA00 = cwo.A00(clo);
                if (abstractC27649CzKA00 != null) {
                    this.A00 = abstractC27649CzKA00;
                    C0DX.A08(1297931315, iA02);
                    return;
                } else {
                    IllegalArgumentException illegalArgumentExceptionA0L = AnonymousClass001.A0L("NuxType not supported");
                    C0DX.A08(-1573019571, iA02);
                    throw illegalArgumentExceptionA0L;
                }
            }
            str = "nuxType";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
