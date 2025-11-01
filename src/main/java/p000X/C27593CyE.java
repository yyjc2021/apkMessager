package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;

/* renamed from: X.CyE */
/* loaded from: classes6.dex */
public final class C27593CyE {
    public Context A00;
    public HPU A01;
    public Function0 A02;
    public boolean A03;

    public final Integer A00(FbUserSession fbUserSession, Community community) {
        C24750yX.A0G(fbUserSession, 0);
        C52712Wn c52712Wn = (C52712Wn) C1C7.A05(fbUserSession, 67855);
        String str = community.A0U;
        boolean zA00 = c52712Wn.A00(43, AbstractC93734aB.A09(str));
        boolean zA002 = c52712Wn.A00(46, Long.parseLong(str));
        boolean zA003 = c52712Wn.A00(47, Long.parseLong(str));
        EnumC50842Md enumC50842Md = community.A0M;
        return (enumC50842Md == EnumC50842Md.A05 || enumC50842Md == EnumC50842Md.A03) ? C0RG.A0Y : !zA003 ? C0RG.A0C : zA00 ? !zA002 ? C0RG.A0N : C0RG.A01 : C0RG.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A01(Context context, FbUserSession fbUserSession, Community community, HPU hpu, MigColorScheme migColorScheme, Function0 function0, long j, boolean z) throws Resources.NotFoundException {
        int i;
        Resources resources;
        int i2;
        String string;
        int i3;
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(migColorScheme, 4);
        AbstractC93754aD.A1M(context, hpu);
        this.A01 = hpu;
        this.A02 = function0;
        this.A00 = context;
        Integer numA00 = A00(fbUserSession, community);
        C23061AwO c23061AwOA00 = C23061AwO.A00(context, migColorScheme);
        int iIntValue = numA00.intValue();
        if (iIntValue != 2) {
            if (iIntValue == 0) {
                i = 2132024659;
            } else if (iIntValue == 1) {
                i = 2132024658;
            } else if (iIntValue == 3) {
                i = 2132024645;
                if (z) {
                    i = 2132024661;
                }
            } else {
                if (iIntValue != 4) {
                    throw C18N.A16();
                }
                i = 2132024643;
            }
            if (!z) {
                i = 2132024641;
            }
        } else {
            i = 2132021532;
            if (z) {
                i = 2132021559;
            }
        }
        c23061AwOA00.A0M(i);
        if (iIntValue != 2) {
            if (iIntValue != 0) {
                if (iIntValue != 1) {
                    if (iIntValue == 3) {
                        i3 = 2132024644;
                        if (z) {
                            i3 = 2132024660;
                        }
                    } else {
                        if (iIntValue != 4) {
                            throw C18N.A16();
                        }
                        i3 = 2132024642;
                    }
                    string = context.getString(i3);
                } else {
                    resources = context.getResources();
                    i2 = 2132024639;
                    if (z) {
                        i2 = 2132024657;
                    }
                }
            } else if (z) {
                string = null;
            } else {
                resources = context.getResources();
                i2 = 2132024640;
            }
            c23061AwOA00.A0J(string);
            c23061AwOA00.A0D(new DialogInterfaceOnClickListenerC27863DBa(context, fbUserSession, community, this, j, z), iIntValue == 2 ? 2132021515 : 2132024635);
            c23061AwOA00.A0B(DCN.A00, 2132019721);
            DialogInterfaceC37358Hog dialogInterfaceC37358HogA0L = c23061AwOA00.A0L();
            dialogInterfaceC37358HogA0L.show();
            if (iIntValue == 2 && iIntValue != 0 && iIntValue != 1 && iIntValue != 3 && iIntValue != 4) {
                throw C18N.A16();
            }
            dialogInterfaceC37358HogA0L.A00.A0K.setTextColor(migColorScheme.B98());
        }
        resources = context.getResources();
        i2 = 2132021531;
        if (z) {
            i2 = 2132021558;
        }
        string = resources.getString(i2);
        c23061AwOA00.A0J(string);
        c23061AwOA00.A0D(new DialogInterfaceOnClickListenerC27863DBa(context, fbUserSession, community, this, j, z), iIntValue == 2 ? 2132021515 : 2132024635);
        c23061AwOA00.A0B(DCN.A00, 2132019721);
        DialogInterfaceC37358Hog dialogInterfaceC37358HogA0L2 = c23061AwOA00.A0L();
        dialogInterfaceC37358HogA0L2.show();
        if (iIntValue == 2) {
        }
        dialogInterfaceC37358HogA0L2.A00.A0K.setTextColor(migColorScheme.B98());
    }
}
