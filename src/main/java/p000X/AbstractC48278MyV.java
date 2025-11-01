package p000X;

import com.google.common.collect.ImmutableList;

/* renamed from: X.MyV, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC48278MyV {
    public final ImmutableList A00;

    public AbstractC48278MyV(ImmutableList immutableList) {
        this.A00 = immutableList;
    }

    public MJV A00() {
        return this instanceof Lya ? MJV.REDEEMABLE_VOUCHER_EXTENSION : this instanceof LyX ? MJV.PROGRESS_EXTENSION : this instanceof LyV ? MJV.PRICE_LIST_EXTENSION : this instanceof LyU ? MJV.ORDER_SUMMARY_EXTENSION : this instanceof LyZ ? MJV.IMAGE_WITH_TEXT_VIEW_EXTENSION : this instanceof LyT ? MJV.IMAGE_VIEW_EXTENSION : this instanceof LyW ? MJV.FOOTER_EXTENSION : this instanceof LyY ? MJV.FBPAY_IMAGE_WITH_TEXT_VIEW_EXTENSION : this instanceof LyS ? MJV.FACEPILE_EXTENSION : this instanceof LyR ? MJV.BUTTON_VIEW_EXTENSION : MJV.AMOUNT_EXTENSION;
    }
}
