package p000X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.stickers.model.Sticker;
import java.util.EnumMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Dxh, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29748Dxh extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f1548$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;
    public final Object A07;
    public final Object A08;
    public final Object A09;
    public final boolean A0A;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29748Dxh(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, int i, boolean z) {
        super(1);
        this.f1548$t = i;
        this.A00 = obj;
        this.A01 = obj2;
        this.A09 = obj3;
        this.A03 = obj4;
        this.A05 = obj5;
        this.A06 = obj6;
        this.A08 = obj7;
        this.A02 = obj8;
        this.A07 = obj9;
        this.A0A = z;
        this.A04 = obj10;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        boolean z;
        if (this.f1548$t == 0) {
            C143036mS c143036mS = (C143036mS) this.A00;
            Context context = (Context) this.A01;
            FbUserSession fbUserSession = ((C166767qn) this.A09).A00;
            C0X0 c0x0 = (C0X0) this.A03;
            C29965E3g c29965E3gA00 = C29965E3g.A00(this.A04, 25);
            Function0 function0 = (Function0) this.A05;
            Function0 function02 = (Function0) this.A06;
            c143036mS.A0L(context, c0x0, (C2ON) this.A02, fbUserSession, (ThreadKey) this.A08, (EnumC170477xf) this.A07, function0, function02, c29965E3gA00, this.A0A);
            return C0Es.A00;
        }
        Sticker sticker = (Sticker) this.A05;
        Object obj2 = this.A06;
        C41681s6 c41681s6 = (C41681s6) this.A00;
        boolean z2 = this.A0A;
        InterfaceC22548AnS interfaceC22548AnS = (InterfaceC22548AnS) this.A08;
        View view = (View) this.A09;
        Fragment fragment = (Fragment) this.A04;
        C146426sY c146426sY = (C146426sY) this.A07;
        Object obj3 = this.A02;
        Object obj4 = this.A03;
        AbstractC93764aE.A13(sticker, obj2, c41681s6);
        AbstractC165617oR.A1U(interfaceC22548AnS, 4, obj3);
        if (!z2 || view == null || c146426sY == null) {
            z = false;
        } else {
            EnumMap enumMap = new EnumMap(EnumC146436sZ.class);
            enumMap.put((EnumMap) EnumC146436sZ.A0A, (EnumC146436sZ) new KI6(1, obj3, obj4, obj2));
            Context contextA00 = C41681s6.A00(c41681s6);
            CKJ ckj = CKJ.A06;
            c146426sY.A03(contextA00, view, fragment, null, sticker, interfaceC22548AnS, ckj, enumMap, C29600DvH.A00);
            c146426sY.A02(contextA00, view, fragment, null, sticker, interfaceC22548AnS, ckj);
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
