package com.facebook.messaging.sharing.broadcastflow.view.rooms;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22361AkM;
import p000X.AbstractC48312Ay;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C0RU;
import p000X.C18N;
import p000X.C23061AwO;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.ECF;
import p000X.GUS;

/* loaded from: classes7.dex */
public final class SpeakeasyDeleteRoomDialogFragment extends AbstractC48312Ay {
    public int A00;
    public boolean A01;
    public C0M4 A02;
    public String A03;
    public String A04;
    public final C273418w A05 = AbstractC22354AkF.A0V(this);

    @Override // p000X.AbstractC48312Ay, p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        Context contextA09;
        int i;
        String strA0t;
        int i2;
        C0M4 c0m4 = this.A02;
        if (c0m4 == null) {
            C24750yX.A0O("alertDialogBuilderFactory");
            throw C0RU.createAndThrow();
        }
        c0m4.get();
        C23061AwO c23061AwOA0U = AbstractC22361AkM.A0U(ECF.A09(this), this.A05);
        c23061AwOA0U.A0M(2132033319);
        int i3 = this.A00;
        if (i3 == 0) {
            contextA09 = ECF.A09(this);
            i = 2132033317;
        } else {
            if (i3 == 1) {
                boolean z = this.A01;
                Context context = getContext();
                if (z) {
                    C24750yX.A0F(context);
                    i2 = 2132033314;
                } else {
                    C24750yX.A0F(context);
                    i2 = 2132033316;
                }
                strA0t = AbstractC22353AkE.A0v(context, i2);
                c23061AwOA0U.A0J(strA0t);
                GUS.A02(c23061AwOA0U, this, 84, 2132033315);
                c23061AwOA0U.A0B(GUS.A00(this, 85), 2132033322);
                return c23061AwOA0U.A03();
            }
            if (i3 != 2) {
                throw AnonymousClass001.A0P("Discard text not found");
            }
            contextA09 = ECF.A09(this);
            i = 2132033318;
        }
        strA0t = C18N.A0t(contextA09, i);
        c23061AwOA0U.A0J(strA0t);
        GUS.A02(c23061AwOA0U, this, 84, 2132033315);
        c23061AwOA0U.A0B(GUS.A00(this, 85), 2132033322);
        return c23061AwOA0U.A03();
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        IllegalStateException illegalStateExceptionA0P;
        int i;
        String string;
        int iA02 = C0DX.A02(-962525017);
        super.onCreate(bundle);
        this.A02 = AbstractC22354AkF.A0O();
        if (bundle != null) {
            this.A01 = bundle.getBoolean("key_can_copy_link");
            String string2 = bundle.getString("key_room_link_url");
            if (string2 != null) {
                this.A04 = string2;
                string = bundle.getString("key_room_id");
                if (string == null) {
                    illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                    i = -801914282;
                }
                this.A03 = string;
                this.A00 = bundle.getInt("key_discard_room_text");
                C0DX.A08(484372182, iA02);
                return;
            }
            illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
            i = 409805540;
            C0DX.A08(i, iA02);
            throw illegalStateExceptionA0P;
        }
        bundle = this.mArguments;
        if (bundle != null) {
            this.A01 = bundle.getBoolean("key_can_copy_link");
            String string3 = bundle.getString("key_room_link_url");
            if (string3 != null) {
                this.A04 = string3;
                string = bundle.getString("key_room_id");
                if (string == null) {
                    illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                    i = 1591224220;
                }
                this.A03 = string;
                this.A00 = bundle.getInt("key_discard_room_text");
                C0DX.A08(484372182, iA02);
                return;
            }
            illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
            i = 191509011;
        } else {
            illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
            i = 1676193482;
        }
        C0DX.A08(i, iA02);
        throw illegalStateExceptionA0P;
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("key_can_copy_link", this.A01);
        bundle.putString("key_room_link_url", this.A04);
        bundle.putString("key_room_id", this.A03);
        bundle.putInt("key_discard_room_text", this.A00);
    }
}
