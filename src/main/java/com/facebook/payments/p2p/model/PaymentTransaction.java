package com.facebook.payments.p2p.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.acra.asyncbroadcastreceiver.AsyncBroadcastReceiverObserver;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.graphservice.interfaces.Tree;
import com.facebook.graphservice.tree.TreeBuilderJNI;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import p000X.AbstractC36434HSp;
import p000X.AbstractC44812L6r;
import p000X.AbstractC93724aA;
import p000X.C45678LiJ;
import p000X.C45909LmF;
import p000X.C48759NRt;
import p000X.C51T;
import p000X.C58462jc;
import p000X.C58482jf;
import p000X.C64Z;
import p000X.ECE;
import p000X.EnumC46606MHo;
import p000X.EnumC56819SXd;
import p000X.HTY;
import p000X.InterfaceC39491no;
import p000X.NE7;
import p000X.NQ3;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class PaymentTransaction implements Parcelable, InterfaceC39491no {
    public static final C58462jc A0F;
    public static final Parcelable.Creator CREATOR;
    public C58462jc A00;
    public Amount A01;
    public Amount A02;
    public CommerceOrder A03;
    public EnumC46606MHo A04;
    public Receiver A05;
    public Sender A06;
    public EnumC56819SXd A07;
    public C45678LiJ A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public boolean A0E;

    static {
        Object obj = HTY.A01;
        A0F = (C58462jc) ((TreeBuilderJNI) C58482jf.A00().newTreeBuilder("PeerToPeerTransferContext", C64Z.class, 299761361)).getResult(C58462jc.class, 299761361);
        CREATOR = C48759NRt.A00(52);
    }

    public PaymentTransaction(NE7 ne7) {
        this.A0B = ne7.A0B;
        this.A04 = ne7.A04;
        this.A0A = ne7.A0A;
        this.A07 = ne7.A07;
        this.A0D = ne7.A0D;
        this.A09 = ne7.A09;
        this.A06 = ne7.A06;
        this.A05 = ne7.A05;
        this.A01 = ne7.A01;
        this.A02 = ne7.A02;
        this.A00 = ne7.A00;
        this.A08 = ne7.A08;
        this.A03 = ne7.A03;
        this.A0C = ne7.A0C;
        this.A0E = ne7.A0E;
        A01(this);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static Tree A00(Amount amount) {
        if (amount == null) {
            return null;
        }
        C64Z c64zA00 = C45909LmF.A00();
        c64zA00.A07("amount_with_offset", amount.mAmountWithOffset);
        c64zA00.setString("currency", amount.mCurrency);
        c64zA00.A07("offset", amount.mOffset);
        return c64zA00.getResult(C45909LmF.class, 57213880);
    }

    public static void A01(PaymentTransaction paymentTransaction) {
        AbstractC44812L6r.A1V(paymentTransaction.A0B);
        EnumC46606MHo enumC46606MHo = paymentTransaction.A04;
        if (enumC46606MHo == null) {
            enumC46606MHo = EnumC46606MHo.UNKNOWN;
        }
        paymentTransaction.A04 = enumC46606MHo;
        String str = paymentTransaction.A0A;
        String str2 = ConstantsKt.CAMERA_ID_FRONT;
        if (str == null) {
            str = ConstantsKt.CAMERA_ID_FRONT;
        }
        paymentTransaction.A0A = str;
        String str3 = paymentTransaction.A09;
        if (str3 == null) {
            str3 = ConstantsKt.CAMERA_ID_FRONT;
        }
        paymentTransaction.A09 = str3;
        String str4 = paymentTransaction.A0D;
        if (str4 != null) {
            str2 = str4;
        }
        paymentTransaction.A0D = str2;
        Sender sender = paymentTransaction.A06;
        if (sender == null) {
            sender = Sender.A00;
        }
        paymentTransaction.A06 = sender;
        Receiver receiver = paymentTransaction.A05;
        if (receiver == null) {
            receiver = Receiver.A00;
        }
        paymentTransaction.A05 = receiver;
        EnumC56819SXd enumC56819SXd = paymentTransaction.A07;
        if (enumC56819SXd == null) {
            enumC56819SXd = EnumC56819SXd.A0Y;
        }
        paymentTransaction.A07 = enumC56819SXd;
        Amount amount = paymentTransaction.A01;
        if (amount == null) {
            amount = Amount.A00;
        }
        paymentTransaction.A01 = amount;
        Amount amount2 = paymentTransaction.A02;
        if (amount2 == null) {
            amount2 = Amount.A01;
        }
        paymentTransaction.A02 = amount2;
        C58462jc c58462jc = paymentTransaction.A00;
        if (c58462jc == null) {
            c58462jc = A0F;
        }
        paymentTransaction.A00 = c58462jc;
    }

    public C58462jc A02() {
        Tree result;
        Tree result2;
        Tree result3 = null;
        if (this.A04 == EnumC46606MHo.UNKNOWN) {
            return null;
        }
        C45678LiJ c45678LiJ = this.A08;
        if (c45678LiJ == null) {
            c45678LiJ = null;
        }
        String strAVe = GraphQLStringDefUtil.A00().AVe(AbstractC93724aA.A00(23), this.A07.toString());
        String strAVe2 = GraphQLStringDefUtil.A00().AVe("GraphQLPeerToPeerTransferSenderStatus", this.A07.toString());
        C58462jc c58462jc = this.A00;
        if (!C58462jc.A07(299761361, c58462jc)) {
            c58462jc = null;
        }
        C64Z c64z = (C64Z) C58482jf.A00().newTreeBuilder(this.A04.mValue, C64Z.class, 1899957318);
        c64z.setTree("amount", A00(this.A01));
        c64z.setTree("amount_fb_discount", A00(this.A02));
        CommerceOrder commerceOrder = this.A03;
        if (commerceOrder == null) {
            result = null;
        } else {
            TreeBuilderJNI treeBuilderJNI = (TreeBuilderJNI) C58482jf.A00().newTreeBuilder(ECE.A00(98), C64Z.class, -2054921640);
            treeBuilderJNI.setString("description", commerceOrder.mDescription);
            treeBuilderJNI.setString("id", commerceOrder.mId);
            treeBuilderJNI.setString("image_url", commerceOrder.mImageUrl);
            treeBuilderJNI.setString("name", commerceOrder.mName);
            treeBuilderJNI.setString("seller_info", commerceOrder.mSellerInfo);
            result = treeBuilderJNI.getResult(C58462jc.class, -2054921640);
        }
        c64z.setTree("commerce_order", result);
        String str = this.A09;
        Preconditions.checkNotNull(str);
        c64z.A08("completed_time", Long.parseLong(str));
        String str2 = this.A0A;
        Preconditions.checkNotNull(str2);
        c64z.A08("creation_time", Long.parseLong(str2));
        c64z.setString("id", this.A0B);
        c64z.setTree("platform_item", (Tree) c45678LiJ);
        Receiver receiver = this.A05;
        if (receiver == null) {
            result2 = null;
        } else {
            C64Z c64zA01 = C58462jc.A01();
            c64zA01.setString("id", receiver.mId);
            c64zA01.A0A("is_messenger_user", receiver.mIsMessengerUser);
            c64zA01.setString("name", receiver.mName);
            result2 = c64zA01.getResult(C58462jc.class, 684260477);
        }
        c64z.setTree("receiver_profile", result2);
        c64z.A09(strAVe, AbstractC36434HSp.A00(392));
        Sender sender = this.A06;
        if (sender != null) {
            C64Z c64zA012 = C58462jc.A01();
            c64zA012.setString("id", sender.mId);
            c64zA012.A0A("is_messenger_user", sender.mIsMessengerUser);
            c64zA012.setString("name", sender.mName);
            result3 = c64zA012.getResult(C58462jc.class, 684260477);
        }
        c64z.setTree("sender", result3);
        c64z.A09(strAVe2, "sender_status");
        c64z.setTree("transfer_context", (Tree) c58462jc);
        String str3 = this.A0D;
        Preconditions.checkNotNull(str3);
        c64z.A08("updated_time", Long.parseLong(str3));
        c64z.setString("order_id", this.A0C);
        return (C58462jc) c64z.getResult(C58462jc.class, 1899957318);
    }

    @Override // p000X.InterfaceC39491no
    public /* bridge */ /* synthetic */ void Ci1() {
        A01(this);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("id", this.A0B);
        stringHelper.add("payment_type", this.A04);
        stringHelper.add("sender", this.A06);
        stringHelper.add(AsyncBroadcastReceiverObserver.RECEIVER, this.A05);
        stringHelper.add("creation_time", this.A0A);
        stringHelper.add("transfer_status", this.A07);
        stringHelper.add("completed_time", this.A09);
        stringHelper.add("updated_time", this.A0D);
        stringHelper.add("amount", this.A01);
        stringHelper.add("amount_fb_discount", this.A02);
        stringHelper.add("transfer_context", this.A00);
        stringHelper.add("platform_item", this.A08);
        stringHelper.add("commerce_order", this.A03);
        stringHelper.add("order_id", this.A0C);
        stringHelper.add("native_receipt_enabled", this.A0E);
        return stringHelper.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A0B);
        C51T.A0F(parcel, this.A04);
        parcel.writeString(this.A0A);
        parcel.writeSerializable(this.A07);
        parcel.writeString(this.A0D);
        parcel.writeString(this.A09);
        parcel.writeParcelable(this.A06, i);
        parcel.writeParcelable(this.A05, i);
        parcel.writeParcelable(this.A01, i);
        parcel.writeParcelable(this.A02, i);
        NQ3.A09(parcel, this.A00);
        NQ3.A09(parcel, this.A08);
        parcel.writeParcelable(this.A03, i);
        parcel.writeString(this.A0C);
        parcel.writeInt(this.A0E ? 1 : 0);
    }

    public PaymentTransaction() {
        this.A0B = null;
        this.A04 = null;
        this.A05 = null;
        this.A06 = null;
        this.A0A = null;
        this.A07 = null;
        this.A09 = null;
        this.A0D = null;
        this.A01 = null;
        this.A02 = null;
        this.A00 = null;
        this.A08 = null;
        this.A03 = null;
        this.A0C = null;
        this.A0E = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
