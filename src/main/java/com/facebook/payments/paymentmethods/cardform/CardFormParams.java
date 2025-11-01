package com.facebook.payments.paymentmethods.cardform;

import android.os.Parcelable;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableMap;
import p000X.C46842MSk;
import p000X.InterfaceC50564OYy;
import p000X.LTH;
import p000X.MVB;
import p000X.NPb;

/* loaded from: classes9.dex */
public interface CardFormParams extends Parcelable {
    static CardFormCommonParams A00(LTH lth) {
        return lth.A0F.A02.AeC();
    }

    static CardFormCommonParams A01(NPb nPb) {
        return nPb.A02.AeC();
    }

    static CardFormCommonParams A02(NPb nPb) {
        Preconditions.checkNotNull(nPb.A02.AeC());
        return nPb.A02.AeC();
    }

    static InterfaceC50564OYy A03(CardFormParams cardFormParams, C46842MSk c46842MSk) {
        CardFormStyle cardFormStyle = cardFormParams.AeC().cardFormStyle;
        ImmutableMap immutableMap = c46842MSk.A02;
        if (!immutableMap.containsKey(cardFormStyle)) {
            cardFormStyle = CardFormStyle.SIMPLE;
        }
        return (InterfaceC50564OYy) ((MVB) immutableMap.get(cardFormStyle)).A01.get();
    }

    CardFormCommonParams AeC();
}
