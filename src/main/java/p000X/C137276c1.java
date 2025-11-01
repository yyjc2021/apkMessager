package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.messaging.attachments.ImageAttachmentUris;
import com.facebook.messaging.attachments.VideoAttachmentData;
import com.facebook.messaging.composer.messagereply.MessageReplySummaryView;
import com.facebook.messaging.model.messages.GenericAdminMessageExtensibleData;
import com.facebook.messaging.model.messages.GenericAdminMessageInfo;
import com.facebook.messaging.model.messages.GroupPollingInfoProperties;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.attachment.image.ThreadViewImageAttachmentView;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.stickers.p111ui.StickerDraweeView;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.6c1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C137276c1 {
    public int A00;
    public Message A01;
    public Message A02;
    public ThreadKey A03;
    public ThreadViewColorScheme A04;
    public final Context A05;
    public final View.OnClickListener A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C137286c2 A0A;
    public final C43961wV A0B;

    public C137276c1(Context context, C43961wV c43961wV) {
        C24750yX.A0G(context, 1);
        this.A05 = context;
        this.A0B = c43961wV;
        this.A06 = new C8r4(this, 10);
        this.A09 = C273318u.A00(65543);
        this.A07 = C273518x.A00(65727);
        this.A08 = C273318u.A00(147727);
        this.A04 = ((C84443wC) new C271818c(68315).get()).A01();
        AbstractC272018e.A0F((C4MP) this.A09.A00.get());
        try {
            C137286c2 c137286c2 = new C137286c2(c43961wV);
            AbstractC272018e.A0D();
            this.A0A = c137286c2;
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }

    public static void A00(MessageReplySummaryView messageReplySummaryView, C43961wV c43961wV, float f) {
        ViewGroup.LayoutParams layoutParams = c43961wV.A01().getLayoutParams();
        C24750yX.A0K(layoutParams, AbstractC165597oP.A00(9));
        layoutParams.width = (int) Math.min(messageReplySummaryView.A01, messageReplySummaryView.A00 * f);
    }

    @NeverInline
    public final void A01() {
        this.A01 = null;
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) C273318u.A05(this.A05, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        this.A0A.A00.A07(0.0d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x03b6  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0157  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A02(FbUserSession fbUserSession, Message message) {
        C0NH c0nhA06;
        String str;
        Resources resources;
        int i;
        Resources resources2;
        int i2;
        Object[] objArr;
        String string;
        ImageAttachmentData imageAttachmentData;
        ThreadViewImageAttachmentView threadViewImageAttachmentView;
        ImmutableList immutableListA0F;
        Uri uri;
        C43961wV c43961wV;
        ImageAttachmentData imageAttachmentData2;
        Context context;
        int i3;
        ImageView imageView;
        C24750yX.A0G(message, 1);
        this.A01 = message;
        ParticipantInfo participantInfo = message.A0L;
        if (participantInfo == null) {
            c0nhA06 = C273418w.A06(this.A07);
            str = "Can't open reply, messageReplySource/senderInfo is null.";
        } else {
            ThreadKey threadKey = this.A03;
            if (threadKey != null && threadKey.equals(message.A0V)) {
                ImmutableSet immutableSet = C2A7.A07;
                ImmutableMap immutableMap = message.A1B;
                if (!immutableMap.containsKey("is_mentorship") || (string = AbstractC93734aB.A13(message)) == null) {
                    if (C2A7.A0V(message)) {
                        resources = this.A05.getResources();
                        i = 2132025875;
                    } else if (((C181278g2) C1C7.A02(null, fbUserSession, 66539)).A00(message)) {
                        resources = this.A05.getResources();
                        i = 2132025881;
                    } else {
                        C273418w.A0G(this.A08);
                        ThreadKey threadKey2 = this.A03;
                        if (threadKey2 != null) {
                            C1925996g c1925996g = (C1925996g) C1C7.A02(null, fbUserSession, 66810);
                            C36611i3 c36611i3 = c1925996g.A00;
                            boolean z = c1925996g.A01;
                            String strA01 = C36611i3.A01(c36611i3, participantInfo, threadKey2);
                            if ((strA01 == null && (strA01 = ((C2NK) c36611i3.A02.get()).A02(participantInfo, z)) == null) || strA01.length() == 0) {
                                String str2 = participantInfo.A0A.A00;
                                if (str2 == null || str2.length() == 0) {
                                    resources = this.A05.getResources();
                                    i = 2132025872;
                                } else {
                                    resources2 = this.A05.getResources();
                                    i2 = 2132025879;
                                    objArr = new Object[]{str2};
                                }
                            } else {
                                resources2 = this.A05.getResources();
                                i2 = 2132025879;
                                objArr = new Object[]{strA01};
                            }
                            string = resources2.getString(i2, objArr);
                            C24750yX.A0C(string);
                        }
                    }
                    string = resources.getString(i);
                    C24750yX.A0C(string);
                }
                if (AbstractC93734aB.A1E(new Object[]{null, message}).size() != 1) {
                    throw AbstractC93744aC.A0V();
                }
                MessageReplySummaryView messageReplySummaryView = (MessageReplySummaryView) AbstractC93744aC.A09(this.A0B);
                messageReplySummaryView.A0F(this.A04);
                TextView textView = messageReplySummaryView.A03;
                String str3 = "titleText";
                if (textView != null) {
                    C0M4 c0m4 = messageReplySummaryView.A04;
                    if (c0m4 == null) {
                        str3 = "emojiUtil";
                    } else {
                        InterfaceC77103i2 interfaceC77103i2 = (InterfaceC77103i2) c0m4.get();
                        TextView textView2 = messageReplySummaryView.A03;
                        if (textView2 != null) {
                            textView.setText(interfaceC77103i2.BjE(string, textView2.getTextSize()));
                            int i4 = this.A00;
                            C43961wV c43961wV2 = messageReplySummaryView.A07;
                            if (c43961wV2 == null) {
                                str3 = "contentTextViewHolder";
                            } else {
                                c43961wV2.A03();
                                C43961wV c43961wV3 = messageReplySummaryView.A06;
                                if (c43961wV3 == null) {
                                    str3 = "contentStickerViewHolder";
                                } else {
                                    c43961wV3.A03();
                                    C43961wV c43961wV4 = messageReplySummaryView.A05;
                                    if (c43961wV4 == null) {
                                        str3 = "contentImageViewHolder";
                                    } else {
                                        c43961wV4.A03();
                                        C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSession, 68163);
                                        if (!immutableMap.containsKey("is_mentorship") || AbstractC93734aB.A13(message) == null) {
                                            String string2 = null;
                                            if (C2A7.A0V(message)) {
                                                c29931LmA0L.get();
                                                GenericAdminMessageInfo genericAdminMessageInfo = message.A0D;
                                                if (genericAdminMessageInfo != null) {
                                                    GenericAdminMessageExtensibleData genericAdminMessageExtensibleData = genericAdminMessageInfo.A03;
                                                    if (genericAdminMessageExtensibleData == null) {
                                                        genericAdminMessageExtensibleData = null;
                                                    }
                                                    GroupPollingInfoProperties groupPollingInfoProperties = (GroupPollingInfoProperties) genericAdminMessageExtensibleData;
                                                    if (groupPollingInfoProperties != null) {
                                                        string2 = groupPollingInfoProperties.A03;
                                                    }
                                                }
                                            } else if (C2A7.A0H(message)) {
                                                string2 = AbstractC93734aB.A13(message);
                                            } else if (C2A7.A0c(message)) {
                                                MessageReplySummaryView.A02(fbUserSession, messageReplySummaryView, messageReplySummaryView.getContext().getString(2132025876));
                                                String str4 = message.A1w;
                                                if (str4 != null) {
                                                    C43961wV c43961wV5 = messageReplySummaryView.A06;
                                                    str3 = "contentStickerViewHolder";
                                                    if (c43961wV5 != null) {
                                                        StickerDraweeView stickerDraweeView = (StickerDraweeView) AbstractC93744aC.A09(c43961wV5);
                                                        stickerDraweeView.A04(fbUserSession, new C82W(MessageReplySummaryView.A09, null, str4, 255, 0, false, false, true, false, false));
                                                        if (C5x9.A04(str4)) {
                                                            stickerDraweeView.setColorFilter(i4);
                                                        } else {
                                                            stickerDraweeView.setColorFilter(0);
                                                        }
                                                        c43961wV = messageReplySummaryView.A06;
                                                        if (c43961wV != null) {
                                                            c43961wV.A04();
                                                            View.OnClickListener onClickListener = this.A06;
                                                            C24750yX.A0G(onClickListener, 0);
                                                            imageView = messageReplySummaryView.A02;
                                                            if (imageView == null) {
                                                                imageView.setOnClickListener(onClickListener);
                                                                C137286c2 c137286c2 = this.A0A;
                                                                AbstractC93744aC.A09(c137286c2.A01).measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                                                                c137286c2.A00.A07(r2.getMeasuredHeight());
                                                                return;
                                                            }
                                                            str3 = "cancelButton";
                                                        }
                                                    }
                                                } else {
                                                    View.OnClickListener onClickListener2 = this.A06;
                                                    C24750yX.A0G(onClickListener2, 0);
                                                    imageView = messageReplySummaryView.A02;
                                                    if (imageView == null) {
                                                    }
                                                }
                                            } else {
                                                C8Z1 c8z1 = (C8Z1) c29931LmA0L.get();
                                                boolean z2 = ((C83343tv) C273418w.A0D(c8z1.A01)).A08(message) >= 1 && c8z1.A06.A00();
                                                C8Z1 c8z12 = (C8Z1) c29931LmA0L.get();
                                                C83343tv c83343tv = (C83343tv) C273418w.A0D(c8z12.A01);
                                                if (z2) {
                                                    ImmutableList immutableListA0E = c83343tv.A0E(message);
                                                    C24750yX.A0C(immutableListA0E);
                                                    if (C0DB.A00(immutableListA0E) && (imageAttachmentData2 = (ImageAttachmentData) immutableListA0E.get(0)) != null) {
                                                        if (C2A7.A0s(message)) {
                                                            context = messageReplySummaryView.getContext();
                                                            i3 = 2132025876;
                                                        } else {
                                                            boolean zA0E = C2A7.A0E(message);
                                                            context = messageReplySummaryView.getContext();
                                                            i3 = 2132025874;
                                                            if (zA0E) {
                                                                i3 = 2132025873;
                                                            }
                                                        }
                                                        String string3 = context.getString(i3);
                                                        C24750yX.A0F(string3);
                                                        MessageReplySummaryView.A02(fbUserSession, messageReplySummaryView, string3);
                                                        int i5 = imageAttachmentData2.A03;
                                                        int i6 = imageAttachmentData2.A02;
                                                        C43961wV c43961wV6 = messageReplySummaryView.A05;
                                                        str3 = "contentImageViewHolder";
                                                        if (c43961wV6 != null) {
                                                            threadViewImageAttachmentView = (ThreadViewImageAttachmentView) AbstractC93744aC.A09(c43961wV6);
                                                            if (i6 > 0) {
                                                                float f = i5 / i6;
                                                                if (f > 0.0f) {
                                                                    C43961wV c43961wV7 = messageReplySummaryView.A05;
                                                                    if (c43961wV7 != null) {
                                                                        A00(messageReplySummaryView, c43961wV7, f);
                                                                    }
                                                                }
                                                            }
                                                            threadViewImageAttachmentView.A0C = message;
                                                            immutableListA0F = threadViewImageAttachmentView.A0K.A0E(message);
                                                            threadViewImageAttachmentView.A0F = immutableListA0F;
                                                            threadViewImageAttachmentView.A0G = AnonymousClass001.A0t();
                                                            ThreadViewImageAttachmentView.A03(fbUserSession, threadViewImageAttachmentView);
                                                            c43961wV = messageReplySummaryView.A05;
                                                            if (c43961wV != null) {
                                                            }
                                                        }
                                                    }
                                                } else if (c83343tv.A0C(message) != null && c8z12.A06.A00()) {
                                                    MessageReplySummaryView.A02(fbUserSession, messageReplySummaryView, messageReplySummaryView.getContext().getString(2132025866));
                                                    VideoAttachmentData videoAttachmentDataA0C = ((C83343tv) C273418w.A0D(((C8Z1) c29931LmA0L.get()).A01)).A0C(message);
                                                    if (videoAttachmentDataA0C != null && (uri = videoAttachmentDataA0C.A0F) != null) {
                                                        int i7 = videoAttachmentDataA0C.A0C;
                                                        int i8 = videoAttachmentDataA0C.A08;
                                                        ImageAttachmentData imageAttachmentData3 = new ImageAttachmentData(null, new ImageAttachmentUris(uri), null, null, null, null, null, null, null, null, null, null, i8, i7, 0L, false, false, false, false, false);
                                                        C43961wV c43961wV8 = messageReplySummaryView.A05;
                                                        str3 = "contentImageViewHolder";
                                                        if (c43961wV8 != null) {
                                                            threadViewImageAttachmentView = (ThreadViewImageAttachmentView) AbstractC93744aC.A09(c43961wV8);
                                                            if (i8 > 0) {
                                                                float f2 = i7 / i8;
                                                                if (f2 > 0.0f) {
                                                                    C43961wV c43961wV9 = messageReplySummaryView.A05;
                                                                    if (c43961wV9 != null) {
                                                                        A00(messageReplySummaryView, c43961wV9, f2);
                                                                    }
                                                                }
                                                            }
                                                            threadViewImageAttachmentView.A0C = message;
                                                            immutableListA0F = ImmutableList.m411of((Object) imageAttachmentData3);
                                                            threadViewImageAttachmentView.A0F = immutableListA0F;
                                                            threadViewImageAttachmentView.A0G = AnonymousClass001.A0t();
                                                            ThreadViewImageAttachmentView.A03(fbUserSession, threadViewImageAttachmentView);
                                                            c43961wV = messageReplySummaryView.A05;
                                                            if (c43961wV != null) {
                                                            }
                                                        }
                                                    }
                                                } else if (C18N.A1V(C1DO.A0A, C1CO.A08(), 36319639319363053L)) {
                                                    C8Z1 c8z13 = (C8Z1) c29931LmA0L.get();
                                                    if (message.A09 != null && c8z13.A06.A00()) {
                                                        ImmutableList immutableListA0F2 = ((C83343tv) C273418w.A0D(((C8Z1) c29931LmA0L.get()).A01)).A0F(message);
                                                        C24750yX.A0C(immutableListA0F2);
                                                        if (C0DB.A00(immutableListA0F2) && (imageAttachmentData = (ImageAttachmentData) immutableListA0F2.get(0)) != null) {
                                                            MessageReplySummaryView.A02(fbUserSession, messageReplySummaryView, messageReplySummaryView.getContext().getString(2132025862));
                                                            int i9 = imageAttachmentData.A03;
                                                            int i10 = imageAttachmentData.A02;
                                                            C43961wV c43961wV10 = messageReplySummaryView.A05;
                                                            str3 = "contentImageViewHolder";
                                                            if (c43961wV10 != null) {
                                                                threadViewImageAttachmentView = (ThreadViewImageAttachmentView) AbstractC93744aC.A09(c43961wV10);
                                                                if (i10 > 0) {
                                                                    float f3 = i9 / i10;
                                                                    if (f3 > 0.0f) {
                                                                        C43961wV c43961wV11 = messageReplySummaryView.A05;
                                                                        if (c43961wV11 != null) {
                                                                            A00(messageReplySummaryView, c43961wV11, f3);
                                                                        }
                                                                    }
                                                                }
                                                                threadViewImageAttachmentView.A0C = message;
                                                                immutableListA0F = threadViewImageAttachmentView.A0K.A0F(message);
                                                                threadViewImageAttachmentView.A0F = immutableListA0F;
                                                                threadViewImageAttachmentView.A0G = AnonymousClass001.A0t();
                                                                ThreadViewImageAttachmentView.A03(fbUserSession, threadViewImageAttachmentView);
                                                                c43961wV = messageReplySummaryView.A05;
                                                                if (c43961wV != null) {
                                                                }
                                                            }
                                                        }
                                                    } else if (((C8Z1) c29931LmA0L.get()).A03(message)) {
                                                        string2 = messageReplySummaryView.getContext().getString(2132025862);
                                                    }
                                                    View.OnClickListener onClickListener22 = this.A06;
                                                    C24750yX.A0G(onClickListener22, 0);
                                                    imageView = messageReplySummaryView.A02;
                                                    if (imageView == null) {
                                                    }
                                                }
                                            }
                                            MessageReplySummaryView.A02(fbUserSession, messageReplySummaryView, string2);
                                            View.OnClickListener onClickListener222 = this.A06;
                                            C24750yX.A0G(onClickListener222, 0);
                                            imageView = messageReplySummaryView.A02;
                                            if (imageView == null) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                C24750yX.A0O(str3);
                throw C0RU.createAndThrow();
            }
            c0nhA06 = C273418w.A06(this.A07);
            str = "Tried to open a reply message for an invalid thread key.";
        }
        c0nhA06.DBI("MessageReplySummaryViewController", str);
        A01();
    }
}
