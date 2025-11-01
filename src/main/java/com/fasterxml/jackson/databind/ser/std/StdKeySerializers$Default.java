package com.fasterxml.jackson.databind.ser.std;

import java.text.DateFormat;
import java.util.Calendar;
import java.util.Date;
import p000X.AbstractC90784Lo;
import p000X.AnonymousClass001;
import p000X.C38791m0;
import p000X.C4MK;
import p000X.EnumC38901mB;
import redex.C$StoreFenceHelper;

/* loaded from: classes3.dex */
public class StdKeySerializers$Default extends StdSerializer {
    public int _typeId;

    public StdKeySerializers$Default(Class cls, int i) {
        super(cls, false);
        this._typeId = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        String strA06;
        switch (this._typeId) {
            case 1:
                Date date = (Date) obj;
                EnumC38901mB enumC38901mB = EnumC38901mB.WRITE_DATE_KEYS_AS_TIMESTAMPS;
                C38791m0 c38791m0 = abstractC90784Lo._config;
                if (c38791m0.A0I(enumC38901mB)) {
                    strA06 = String.valueOf(date.getTime());
                } else {
                    DateFormat dateFormat = abstractC90784Lo._dateFormat;
                    if (dateFormat == null) {
                        dateFormat = (DateFormat) c38791m0._base._dateFormat.clone();
                        abstractC90784Lo._dateFormat = dateFormat;
                    }
                    strA06 = dateFormat.format(date);
                }
                c4mk.A16(strA06);
            case 2:
                long timeInMillis = ((Calendar) obj).getTimeInMillis();
                EnumC38901mB enumC38901mB2 = EnumC38901mB.WRITE_DATE_KEYS_AS_TIMESTAMPS;
                C38791m0 c38791m02 = abstractC90784Lo._config;
                if (c38791m02.A0I(enumC38901mB2)) {
                    strA06 = String.valueOf(timeInMillis);
                } else {
                    DateFormat dateFormat2 = abstractC90784Lo._dateFormat;
                    if (dateFormat2 == null) {
                        dateFormat2 = (DateFormat) c38791m02._base._dateFormat.clone();
                        abstractC90784Lo._dateFormat = dateFormat2;
                    }
                    strA06 = dateFormat2.format(new Date(timeInMillis));
                }
                c4mk.A16(strA06);
            case 3:
                strA06 = ((Class) obj).getName();
                c4mk.A16(strA06);
            case 4:
                EnumC38901mB enumC38901mB3 = EnumC38901mB.WRITE_ENUMS_USING_TO_STRING;
                C38791m0 c38791m03 = abstractC90784Lo._config;
                if (!c38791m03.A0I(enumC38901mB3)) {
                    Enum r7 = (Enum) obj;
                    strA06 = c38791m03.A0I(EnumC38901mB.WRITE_ENUM_KEYS_USING_INDEX) ? String.valueOf(r7.ordinal()) : r7.name();
                }
                c4mk.A16(strA06);
            case 5:
            case 6:
                c4mk.A0t(AnonymousClass001.A07(obj));
                return;
            case 7:
                strA06 = abstractC90784Lo._config._base._defaultBase64.A06((byte[]) obj);
                c4mk.A16(strA06);
        }
        strA06 = obj.toString();
        c4mk.A16(strA06);
    }
}
