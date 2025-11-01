package com.facebook.papaya.mldw;

import com.facebook.papaya.mldw.type.DataType;
import com.facebook.papaya.mldw.type.FloatType;
import com.facebook.papaya.mldw.type.IntType;
import com.facebook.papaya.mldw.type.NullType;
import com.facebook.papaya.mldw.type.StringType;
import com.google.common.base.Preconditions;
import java.util.Locale;
import p000X.AbstractC44813L6s;
import p000X.AnonymousClass001;
import p000X.C20050pB;

/* loaded from: classes9.dex */
public final class DataValue {
    public static final DataValue $redex_init_class = null;
    public DataType mDataType;
    public Float mFloatValue;
    public Long mIntValue;
    public String mStringValue;

    static {
        C20050pB.loadLibrary("papaya-mldw");
    }

    public DataValue(Float f) {
        AbstractC44813L6s.A15(this);
        this.mDataType = new FloatType();
        this.mFloatValue = f;
    }

    private void checkIsNotNull() {
        if (getIsNull()) {
            throw AnonymousClass001.A0T("The data value is null!");
        }
    }

    private void checkType(DataType dataType) {
        if (!this.mDataType.equals(dataType)) {
            throw AnonymousClass001.A0T(String.format(Locale.US, "Trying to access %s as %s!", this.mDataType.toString(), dataType.toString()));
        }
    }

    public DataType getDataType() {
        checkIsNotNull();
        return this.mDataType;
    }

    public float getFloatValue() {
        checkIsNotNull();
        checkType(new FloatType());
        Float f = this.mFloatValue;
        Preconditions.checkNotNull(f);
        return f.floatValue();
    }

    public long getIntValue() {
        checkIsNotNull();
        checkType(new IntType());
        Long l = this.mIntValue;
        Preconditions.checkNotNull(l);
        return l.longValue();
    }

    public boolean getIsNull() {
        return this.mDataType.equals(new NullType());
    }

    public String getStringValue() {
        checkIsNotNull();
        checkType(new StringType());
        String str = this.mStringValue;
        Preconditions.checkNotNull(str);
        return str;
    }

    public DataValue(Long l) {
        AbstractC44813L6s.A15(this);
        this.mDataType = new IntType();
        this.mIntValue = l;
    }

    public DataValue(String str) {
        AbstractC44813L6s.A15(this);
        this.mDataType = new StringType();
        this.mStringValue = str;
    }

    public DataValue() {
        AbstractC44813L6s.A15(this);
    }
}
