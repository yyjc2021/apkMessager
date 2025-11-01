package p000X;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import com.facebook.iorg.common.zero.IorgDialogDisplayContext;
import com.google.common.base.Preconditions;
import java.io.IOException;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.HqX */
/* loaded from: classes8.dex */
public abstract class AbstractC37432HqX extends C4C1 implements C0LR {
    public static final String __redex_internal_original_name = "IorgDialogFragment";
    public JL7 A00;
    public boolean A01 = false;
    public final CopyOnWriteArrayList A02 = new CopyOnWriteArrayList();

    @Override // p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        JL7 jl7 = this.A00;
        Preconditions.checkNotNull(jl7);
        IorgDialogDisplayContext iorgDialogDisplayContext = !requireArguments().containsKey("dialog_context") ? null : (IorgDialogDisplayContext) requireArguments().getParcelable("dialog_context");
        synchronized (jl7) {
            if (iorgDialogDisplayContext != null) {
                EnumMap enumMap = jl7.A00;
                enumMap.put((EnumMap) iorgDialogDisplayContext, (IorgDialogDisplayContext) Integer.valueOf(((Integer) enumMap.get(iorgDialogDisplayContext)).intValue() + 1));
            }
        }
        Dialog dialogA0y = super.A0y(bundle);
        C5ET.A00(dialogA0y);
        return dialogA0y;
    }

    public void A1J() {
        C0X0 c0x0 = this.mFragmentManager;
        if (c0x0 == null || !C0A8.A01(c0x0)) {
            this.A01 = true;
        } else {
            A0z();
        }
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) throws IOException {
        int iA02 = C0DX.A02(440034883);
        super.onCreate(bundle);
        this.A00 = (JL7) C272118f.A01(115395);
        this.A01 = false;
        C0DX.A08(204850943, iA02);
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-782800822);
        super.onDestroyView();
        JL7 jl7 = this.A00;
        Preconditions.checkNotNull(jl7);
        IorgDialogDisplayContext iorgDialogDisplayContext = !requireArguments().containsKey("dialog_context") ? null : (IorgDialogDisplayContext) requireArguments().getParcelable("dialog_context");
        synchronized (jl7) {
            if (iorgDialogDisplayContext != null) {
                EnumMap enumMap = jl7.A00;
                int iIntValue = ((Integer) enumMap.get(iorgDialogDisplayContext)).intValue() - 1;
                if (iIntValue < 0) {
                    C18960nH.A0C(JL7.class, "mDialogDisplayMap contained negative value for context %s", iorgDialogDisplayContext.name());
                    iIntValue = 0;
                }
                enumMap.put((EnumMap) iorgDialogDisplayContext, (IorgDialogDisplayContext) Integer.valueOf(iIntValue));
            }
        }
        C0DX.A08(1081161843, iA02);
    }

    @Override // p000X.C09Z, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        Iterator it = this.A02.iterator();
        if (it.hasNext()) {
            it.next();
            throw AnonymousClass001.A0R("onDismiss");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(1465686872);
        super.onResume();
        if (this.A01) {
            A0z();
        }
        C0DX.A08(941585617, iA02);
    }
}
