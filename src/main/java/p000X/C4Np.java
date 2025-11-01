package p000X;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.resources.compat.RedexResourcesCompat;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* renamed from: X.4Np, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4Np {
    public static final int[] A04 = {0, 4, 8};
    public static SparseIntArray A02 = new SparseIntArray();
    public static SparseIntArray A03 = new SparseIntArray();
    public HashMap A01 = AnonymousClass001.A0w();
    public HashMap A00 = AnonymousClass001.A0w();

    static {
        A01(A01(A01(A01(A01(A01(A01(A01(A01(A01(A01(A01(A01(A01(A01(A01(A01(A01(A01(A01(A01(A01(A01(A01(A01(A01(A01(A01(A01(A01(A01(A01(A01(A01(A01(A01(A01(A01(A01(A01(A01(A01(A01(A01(A01(A01(A01(A01(A01(A01(A01(A01(A01(A01(A01(A01(A01(A01(A01(A01(A01(A01(A01(A01(A01(A01(A01(A01(A01(A01(A01(A01(A01(A01(A01(A01(A01(A01(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02, 82, 25), 83, 26), 85, 29), 86, 30), 92, 36), 91, 35), 63, 4), 62, 3), 58, 1), 60, 91), 59, 92), 101, 6), 102, 7), 70, 17), 71, 18), 72, 19), 54, 99), 0, 27), 87, 32), 88, 33), 69, 10), 68, 9), 106, 13), 109, 16), 107, 14), EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1, 11), MinidumpReader.MODULE_FULL_SIZE, 15), 105, 12), 95, 40), 80, 39), 79, 41), 94, 42), 78, 20), 93, 37), 67, 5), 81, 87), 90, 87), 84, 87), 61, 87), 57, 87), 5, 24), 7, 28), 23, 31), 24, 8), 6, 34), 8, 2), 3, 23), 4, 21), 96, 95), 73, 96), 2, 22), 13, 43), 26, 44), 21, 45), 22, 46), 20, 60), 18, 47), 19, 48), 14, 49), 15, 50), 16, 51), 17, 52), 25, 53), 97, 54), 74, 55), 98, 56), 75, 57), 99, 58), 76, 59), 64, 61), 66, 62), 65, 63), 28, 64), 121, 65), 35, 66), 122, 67), 113, 79), 1, 38), 112, 68), 100, 69), 77, 70), 111, 97), 32, 71), 30, 72), 31, 73), 33, 74), 29, 75), 114, 76), 89, 77), 123, 78), 56, 80), 55, 81), 116, 82), HucClient.BODY_UPLOAD_TIMEOUT_SECONDS, 83), 119, 84), 118, 85), 117, 86), 85, 6), 85, 7), 0, 27), 89, 13), 92, 16), 90, 14), 87, 11), 91, 15), 88, 12), 78, 40), 71, 39), 70, 41), 77, 42), 69, 20), 76, 37), 60, 5), 72, 87), 75, 87), 73, 87), 57, 87), 56, 87), 5, 24), 7, 28), 23, 31), 24, 8), 6, 34), 8, 2), 3, 23), 4, 21), 79, 95), 64, 96), 2, 22), 13, 43), 26, 44), 21, 45), 22, 46), 20, 60), 18, 47), 19, 48), 14, 49), 15, 50), 16, 51), 17, 52), 25, 53), 80, 54), 65, 55), 81, 56), 66, 57), 82, 58), 67, 59), 59, 62), 58, 63), 28, 64), 105, 65), 34, 66), 106, 67), 96, 79), 1, 38), 97, 98), 95, 68), 83, 69), 68, 70), 32, 71), 30, 72), 31, 73), 33, 74), 29, 75), 98, 76), 74, 77), 107, 78), 55, 80), 54, 81), 100, 82), EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1, 83), 103, 84), 102, 85), 101, 86).append(94, 97);
    }

    @NeverInline
    public C4Np() {
    }

    public static int A00(TypedArray typedArray, int i, int i2) {
        int resourceId = typedArray.getResourceId(i, i2);
        return resourceId == -1 ? typedArray.getInt(i, -1) : resourceId;
    }

    public static SparseIntArray A01(SparseIntArray sparseIntArray, int i, int i2) {
        sparseIntArray.append(i, i2);
        return A03;
    }

    public static SparseIntArray A02(SparseIntArray sparseIntArray, int i, int i2) {
        sparseIntArray.append(i, i2);
        return A02;
    }

    public static C91204No A03(Context context, AttributeSet attributeSet, boolean z) {
        StringBuilder sbA0k;
        String str;
        C4Nn c4Nn;
        C91204No c91204No = new C91204No();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, z ? AbstractC84433wA.A02 : AbstractC84433wA.A00);
        if (z) {
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            C92464Ug c92464Ug = new C92464Ug();
            c91204No.A01 = c92464Ug;
            C4Nn c4Nn2 = c91204No.A04;
            c4Nn2.A0C = false;
            C91194Nm c91194Nm = c91204No.A03;
            c91194Nm.A12 = false;
            C91174Nk c91174Nk = c91204No.A05;
            c91174Nk.A04 = false;
            C91184Nl c91184Nl = c91204No.A06;
            c91184Nl.A0D = false;
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                switch (A03.get(index)) {
                    case 2:
                        c92464Ug.A01(2, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c91194Nm.A0C));
                        break;
                    case 3:
                    case 4:
                    case 9:
                    case 10:
                    case 25:
                    case 26:
                    case 29:
                    case 30:
                    case 32:
                    case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                    case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                    case 36:
                    case 61:
                    case 88:
                    case 89:
                    case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                    case 91:
                    case 92:
                    default:
                        Log.w("ConstraintSet", AbstractC10760Rg.A0H(A02.get(index), "Unknown attribute 0x", Integer.toHexString(index), "   "));
                        break;
                    case 5:
                        c92464Ug.A02(5, typedArrayObtainStyledAttributes.getString(index));
                        break;
                    case 6:
                        c92464Ug.A01(6, typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, c91194Nm.A0H));
                        break;
                    case 7:
                        c92464Ug.A01(7, typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, c91194Nm.A0I));
                        break;
                    case 8:
                        c92464Ug.A01(8, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c91194Nm.A0J));
                        break;
                    case 11:
                        c92464Ug.A01(11, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c91194Nm.A0N));
                        break;
                    case 12:
                        c92464Ug.A01(12, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c91194Nm.A0O));
                        break;
                    case 13:
                        c92464Ug.A01(13, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c91194Nm.A0P));
                        break;
                    case 14:
                        c92464Ug.A01(14, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c91194Nm.A0Q));
                        break;
                    case 15:
                        c92464Ug.A01(15, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c91194Nm.A0R));
                        break;
                    case 16:
                        c92464Ug.A01(16, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c91194Nm.A0S));
                        break;
                    case 17:
                        c92464Ug.A01(17, typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, c91194Nm.A0T));
                        break;
                    case 18:
                        c92464Ug.A01(18, typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, c91194Nm.A0U));
                        break;
                    case 19:
                        c92464Ug.A00(19, typedArrayObtainStyledAttributes.getFloat(index, c91194Nm.A01));
                        break;
                    case 20:
                        c92464Ug.A00(20, typedArrayObtainStyledAttributes.getFloat(index, c91194Nm.A03));
                        break;
                    case 21:
                        c92464Ug.A01(21, typedArrayObtainStyledAttributes.getLayoutDimension(index, c91194Nm.A0e));
                        break;
                    case 22:
                        c92464Ug.A01(22, A04[typedArrayObtainStyledAttributes.getInt(index, c91174Nk.A03)]);
                        break;
                    case 23:
                        c92464Ug.A01(23, typedArrayObtainStyledAttributes.getLayoutDimension(index, c91194Nm.A0g));
                        break;
                    case 24:
                        c92464Ug.A01(24, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c91194Nm.A0Z));
                        break;
                    case 27:
                        c92464Ug.A01(27, typedArrayObtainStyledAttributes.getInt(index, c91194Nm.A0i));
                        break;
                    case 28:
                        c92464Ug.A01(28, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c91194Nm.A0j));
                        break;
                    case 31:
                        c92464Ug.A01(31, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c91194Nm.A0m));
                        break;
                    case 34:
                        c92464Ug.A01(34, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c91194Nm.A0p));
                        break;
                    case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                        c92464Ug.A00(37, typedArrayObtainStyledAttributes.getFloat(index, c91194Nm.A05));
                        break;
                    case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, c91204No.A00);
                        c91204No.A00 = resourceId;
                        c92464Ug.A01(38, resourceId);
                        break;
                    case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                        c92464Ug.A00(39, typedArrayObtainStyledAttributes.getFloat(index, c91194Nm.A04));
                        break;
                    case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                        c92464Ug.A00(40, typedArrayObtainStyledAttributes.getFloat(index, c91194Nm.A06));
                        break;
                    case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                        c92464Ug.A01(41, typedArrayObtainStyledAttributes.getInt(index, c91194Nm.A0Y));
                        break;
                    case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                        c92464Ug.A01(42, typedArrayObtainStyledAttributes.getInt(index, c91194Nm.A0s));
                        break;
                    case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                        c92464Ug.A00(43, typedArrayObtainStyledAttributes.getFloat(index, c91174Nk.A00));
                        break;
                    case 44:
                        c92464Ug.A03(44, true);
                        c92464Ug.A00(44, typedArrayObtainStyledAttributes.getDimension(index, c91184Nl.A00));
                        break;
                    case 45:
                        c92464Ug.A00(45, typedArrayObtainStyledAttributes.getFloat(index, c91184Nl.A02));
                        break;
                    case 46:
                        c92464Ug.A00(46, typedArrayObtainStyledAttributes.getFloat(index, c91184Nl.A03));
                        break;
                    case 47:
                        c92464Ug.A00(47, typedArrayObtainStyledAttributes.getFloat(index, c91184Nl.A04));
                        break;
                    case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                        c92464Ug.A00(48, typedArrayObtainStyledAttributes.getFloat(index, c91184Nl.A05));
                        break;
                    case 49:
                        c92464Ug.A00(49, typedArrayObtainStyledAttributes.getDimension(index, c91184Nl.A06));
                        break;
                    case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                        c92464Ug.A00(50, typedArrayObtainStyledAttributes.getDimension(index, c91184Nl.A07));
                        break;
                    case 51:
                        c92464Ug.A00(51, typedArrayObtainStyledAttributes.getDimension(index, c91184Nl.A08));
                        break;
                    case 52:
                        c92464Ug.A00(52, typedArrayObtainStyledAttributes.getDimension(index, c91184Nl.A09));
                        break;
                    case 53:
                        c92464Ug.A00(53, typedArrayObtainStyledAttributes.getDimension(index, c91184Nl.A0A));
                        break;
                    case 54:
                        c92464Ug.A01(54, typedArrayObtainStyledAttributes.getInt(index, c91194Nm.A0t));
                        break;
                    case 55:
                        c92464Ug.A01(55, typedArrayObtainStyledAttributes.getInt(index, c91194Nm.A0V));
                        break;
                    case C0251MC.android_payment.__CONFIG__ /* 56 */:
                        c92464Ug.A01(56, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c91194Nm.A0u));
                        break;
                    case 57:
                        c92464Ug.A01(57, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c91194Nm.A0W));
                        break;
                    case 58:
                        c92464Ug.A01(58, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c91194Nm.A0v));
                        break;
                    case 59:
                        c92464Ug.A01(59, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c91194Nm.A0X));
                        break;
                    case 60:
                        c92464Ug.A00(60, typedArrayObtainStyledAttributes.getFloat(index, c91184Nl.A01));
                        break;
                    case 62:
                        c92464Ug.A01(62, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c91194Nm.A0G));
                        break;
                    case StringTreeSet.PAYLOAD_MASK /* 63 */:
                        c92464Ug.A00(63, typedArrayObtainStyledAttributes.getFloat(index, c91194Nm.A00));
                        break;
                    case 64:
                        c92464Ug.A01(64, A00(typedArrayObtainStyledAttributes, index, c4Nn2.A04));
                        break;
                    case 65:
                        if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                            c92464Ug.A02(65, typedArrayObtainStyledAttributes.getString(index));
                            break;
                        } else {
                            c92464Ug.A02(65, AbstractC92264Ta.A00[typedArrayObtainStyledAttributes.getInteger(index, 0)]);
                            break;
                        }
                    case 66:
                        c92464Ug.A01(66, typedArrayObtainStyledAttributes.getInt(index, 0));
                        break;
                    case 67:
                        c92464Ug.A00(67, typedArrayObtainStyledAttributes.getFloat(index, c4Nn2.A01));
                        break;
                    case 68:
                        c92464Ug.A00(68, typedArrayObtainStyledAttributes.getFloat(index, c91174Nk.A01));
                        break;
                    case 69:
                        c92464Ug.A00(69, typedArrayObtainStyledAttributes.getFloat(index, 1.0f));
                        break;
                    case 70:
                        c92464Ug.A00(70, typedArrayObtainStyledAttributes.getFloat(index, 1.0f));
                        break;
                    case 71:
                        Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                        break;
                    case 72:
                        c92464Ug.A01(72, typedArrayObtainStyledAttributes.getInt(index, c91194Nm.A0c));
                        break;
                    case 73:
                        c92464Ug.A01(73, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c91194Nm.A0d));
                        break;
                    case 74:
                        c92464Ug.A02(74, typedArrayObtainStyledAttributes.getString(index));
                        break;
                    case 75:
                        c92464Ug.A03(75, typedArrayObtainStyledAttributes.getBoolean(index, c91194Nm.A13));
                        break;
                    case 76:
                        c92464Ug.A01(76, typedArrayObtainStyledAttributes.getInt(index, c4Nn2.A06));
                        break;
                    case 77:
                        c92464Ug.A02(77, typedArrayObtainStyledAttributes.getString(index));
                        break;
                    case 78:
                        c92464Ug.A01(78, typedArrayObtainStyledAttributes.getInt(index, c91174Nk.A02));
                        break;
                    case 79:
                        c92464Ug.A00(79, typedArrayObtainStyledAttributes.getFloat(index, c4Nn2.A00));
                        break;
                    case 80:
                        c92464Ug.A03(80, typedArrayObtainStyledAttributes.getBoolean(index, c91194Nm.A10));
                        break;
                    case 81:
                        c92464Ug.A03(81, typedArrayObtainStyledAttributes.getBoolean(index, c91194Nm.A0z));
                        break;
                    case 82:
                        c92464Ug.A01(82, typedArrayObtainStyledAttributes.getInteger(index, c4Nn2.A03));
                        break;
                    case 83:
                        c92464Ug.A01(83, A00(typedArrayObtainStyledAttributes, index, c91184Nl.A0B));
                        break;
                    case 84:
                        c92464Ug.A01(84, typedArrayObtainStyledAttributes.getInteger(index, c4Nn2.A09));
                        break;
                    case 85:
                        c92464Ug.A00(85, typedArrayObtainStyledAttributes.getFloat(index, c4Nn2.A02));
                        break;
                    case 86:
                        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(index);
                        if (typedValuePeekValue.type == 1) {
                            int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                            c4Nn2.A08 = resourceId2;
                            c92464Ug.A01(89, resourceId2);
                            if (c4Nn2.A08 != -1) {
                                c92464Ug.A01(88, -2);
                                break;
                            } else {
                                break;
                            }
                        } else if (typedValuePeekValue.type == 3) {
                            String string = typedArrayObtainStyledAttributes.getString(index);
                            c4Nn2.A0A = string;
                            c92464Ug.A02(90, string);
                            if (c4Nn2.A0A.indexOf("/") > 0) {
                                int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                                c4Nn2.A08 = resourceId3;
                                c92464Ug.A01(89, resourceId3);
                                c92464Ug.A01(88, -2);
                                break;
                            } else {
                                c92464Ug.A01(88, -1);
                                break;
                            }
                        } else {
                            c92464Ug.A01(88, typedArrayObtainStyledAttributes.getInteger(index, c4Nn2.A08));
                            break;
                        }
                    case 87:
                        Log.w("ConstraintSet", AbstractC10760Rg.A0H(A02.get(index), "unused attribute 0x", Integer.toHexString(index), "   "));
                        break;
                    case 93:
                        c92464Ug.A01(93, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c91194Nm.A08));
                        break;
                    case 94:
                        c92464Ug.A01(94, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c91194Nm.A0M));
                        break;
                    case 95:
                        A05(typedArrayObtainStyledAttributes, c92464Ug, index, 0);
                        break;
                    case 96:
                        A05(typedArrayObtainStyledAttributes, c92464Ug, index, 1);
                        break;
                    case 97:
                        c92464Ug.A01(97, typedArrayObtainStyledAttributes.getInt(index, c91194Nm.A0h));
                        break;
                    case 98:
                        if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                            typedArrayObtainStyledAttributes.getString(index);
                            break;
                        } else {
                            c91204No.A00 = typedArrayObtainStyledAttributes.getResourceId(index, c91204No.A00);
                            break;
                        }
                    case 99:
                        c92464Ug.A03(99, typedArrayObtainStyledAttributes.getBoolean(index, c91194Nm.A11));
                        break;
                }
            }
        } else {
            int indexCount2 = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i2 = 0; i2 < indexCount2; i2++) {
                int index2 = typedArrayObtainStyledAttributes.getIndex(i2);
                if (index2 != 1 && 23 != index2 && 24 != index2) {
                    c91204No.A04.A0C = true;
                    c91204No.A03.A12 = true;
                    c91204No.A05.A04 = true;
                    c91204No.A06.A0D = true;
                }
                SparseIntArray sparseIntArray = A02;
                switch (sparseIntArray.get(index2)) {
                    case 1:
                        C91194Nm c91194Nm2 = c91204No.A03;
                        c91194Nm2.A09 = A00(typedArrayObtainStyledAttributes, index2, c91194Nm2.A09);
                        continue;
                    case 2:
                        C91194Nm c91194Nm3 = c91204No.A03;
                        c91194Nm3.A0C = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c91194Nm3.A0C);
                        continue;
                    case 3:
                        C91194Nm c91194Nm4 = c91204No.A03;
                        c91194Nm4.A0D = A00(typedArrayObtainStyledAttributes, index2, c91194Nm4.A0D);
                        continue;
                    case 4:
                        C91194Nm c91194Nm5 = c91204No.A03;
                        c91194Nm5.A0E = A00(typedArrayObtainStyledAttributes, index2, c91194Nm5.A0E);
                        continue;
                    case 5:
                        c91204No.A03.A0w = typedArrayObtainStyledAttributes.getString(index2);
                        continue;
                    case 6:
                        C91194Nm c91194Nm6 = c91204No.A03;
                        c91194Nm6.A0H = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index2, c91194Nm6.A0H);
                        continue;
                    case 7:
                        C91194Nm c91194Nm7 = c91204No.A03;
                        c91194Nm7.A0I = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index2, c91194Nm7.A0I);
                        continue;
                    case 8:
                        C91194Nm c91194Nm8 = c91204No.A03;
                        c91194Nm8.A0J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c91194Nm8.A0J);
                        continue;
                    case 9:
                        C91194Nm c91194Nm9 = c91204No.A03;
                        c91194Nm9.A0K = A00(typedArrayObtainStyledAttributes, index2, c91194Nm9.A0K);
                        continue;
                    case 10:
                        C91194Nm c91194Nm10 = c91204No.A03;
                        c91194Nm10.A0L = A00(typedArrayObtainStyledAttributes, index2, c91194Nm10.A0L);
                        continue;
                    case 11:
                        C91194Nm c91194Nm11 = c91204No.A03;
                        c91194Nm11.A0N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c91194Nm11.A0N);
                        continue;
                    case 12:
                        C91194Nm c91194Nm12 = c91204No.A03;
                        c91194Nm12.A0O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c91194Nm12.A0O);
                        continue;
                    case 13:
                        C91194Nm c91194Nm13 = c91204No.A03;
                        c91194Nm13.A0P = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c91194Nm13.A0P);
                        continue;
                    case 14:
                        C91194Nm c91194Nm14 = c91204No.A03;
                        c91194Nm14.A0Q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c91194Nm14.A0Q);
                        continue;
                    case 15:
                        C91194Nm c91194Nm15 = c91204No.A03;
                        c91194Nm15.A0R = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c91194Nm15.A0R);
                        continue;
                    case 16:
                        C91194Nm c91194Nm16 = c91204No.A03;
                        c91194Nm16.A0S = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c91194Nm16.A0S);
                        continue;
                    case 17:
                        C91194Nm c91194Nm17 = c91204No.A03;
                        c91194Nm17.A0T = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index2, c91194Nm17.A0T);
                        continue;
                    case 18:
                        C91194Nm c91194Nm18 = c91204No.A03;
                        c91194Nm18.A0U = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index2, c91194Nm18.A0U);
                        continue;
                    case 19:
                        C91194Nm c91194Nm19 = c91204No.A03;
                        c91194Nm19.A01 = typedArrayObtainStyledAttributes.getFloat(index2, c91194Nm19.A01);
                        continue;
                    case 20:
                        C91194Nm c91194Nm20 = c91204No.A03;
                        c91194Nm20.A03 = typedArrayObtainStyledAttributes.getFloat(index2, c91194Nm20.A03);
                        continue;
                    case 21:
                        C91194Nm c91194Nm21 = c91204No.A03;
                        c91194Nm21.A0e = typedArrayObtainStyledAttributes.getLayoutDimension(index2, c91194Nm21.A0e);
                        continue;
                    case 22:
                        C91174Nk c91174Nk2 = c91204No.A05;
                        int i3 = typedArrayObtainStyledAttributes.getInt(index2, c91174Nk2.A03);
                        c91174Nk2.A03 = i3;
                        c91174Nk2.A03 = A04[i3];
                        continue;
                    case 23:
                        C91194Nm c91194Nm22 = c91204No.A03;
                        c91194Nm22.A0g = typedArrayObtainStyledAttributes.getLayoutDimension(index2, c91194Nm22.A0g);
                        continue;
                    case 24:
                        C91194Nm c91194Nm23 = c91204No.A03;
                        c91194Nm23.A0Z = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c91194Nm23.A0Z);
                        continue;
                    case 25:
                        C91194Nm c91194Nm24 = c91204No.A03;
                        c91194Nm24.A0a = A00(typedArrayObtainStyledAttributes, index2, c91194Nm24.A0a);
                        continue;
                    case 26:
                        C91194Nm c91194Nm25 = c91204No.A03;
                        c91194Nm25.A0b = A00(typedArrayObtainStyledAttributes, index2, c91194Nm25.A0b);
                        continue;
                    case 27:
                        C91194Nm c91194Nm26 = c91204No.A03;
                        c91194Nm26.A0i = typedArrayObtainStyledAttributes.getInt(index2, c91194Nm26.A0i);
                        continue;
                    case 28:
                        C91194Nm c91194Nm27 = c91204No.A03;
                        c91194Nm27.A0j = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c91194Nm27.A0j);
                        continue;
                    case 29:
                        C91194Nm c91194Nm28 = c91204No.A03;
                        c91194Nm28.A0k = A00(typedArrayObtainStyledAttributes, index2, c91194Nm28.A0k);
                        continue;
                    case 30:
                        C91194Nm c91194Nm29 = c91204No.A03;
                        c91194Nm29.A0l = A00(typedArrayObtainStyledAttributes, index2, c91194Nm29.A0l);
                        continue;
                    case 31:
                        C91194Nm c91194Nm30 = c91204No.A03;
                        c91194Nm30.A0m = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c91194Nm30.A0m);
                        continue;
                    case 32:
                        C91194Nm c91194Nm31 = c91204No.A03;
                        c91194Nm31.A0n = A00(typedArrayObtainStyledAttributes, index2, c91194Nm31.A0n);
                        continue;
                    case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                        C91194Nm c91194Nm32 = c91204No.A03;
                        c91194Nm32.A0o = A00(typedArrayObtainStyledAttributes, index2, c91194Nm32.A0o);
                        continue;
                    case 34:
                        C91194Nm c91194Nm33 = c91204No.A03;
                        c91194Nm33.A0p = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c91194Nm33.A0p);
                        continue;
                    case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                        C91194Nm c91194Nm34 = c91204No.A03;
                        c91194Nm34.A0q = A00(typedArrayObtainStyledAttributes, index2, c91194Nm34.A0q);
                        continue;
                    case 36:
                        C91194Nm c91194Nm35 = c91204No.A03;
                        c91194Nm35.A0r = A00(typedArrayObtainStyledAttributes, index2, c91194Nm35.A0r);
                        continue;
                    case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                        C91194Nm c91194Nm36 = c91204No.A03;
                        c91194Nm36.A05 = typedArrayObtainStyledAttributes.getFloat(index2, c91194Nm36.A05);
                        continue;
                    case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                        c91204No.A00 = typedArrayObtainStyledAttributes.getResourceId(index2, c91204No.A00);
                        continue;
                    case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                        C91194Nm c91194Nm37 = c91204No.A03;
                        c91194Nm37.A04 = typedArrayObtainStyledAttributes.getFloat(index2, c91194Nm37.A04);
                        continue;
                    case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                        C91194Nm c91194Nm38 = c91204No.A03;
                        c91194Nm38.A06 = typedArrayObtainStyledAttributes.getFloat(index2, c91194Nm38.A06);
                        continue;
                    case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                        C91194Nm c91194Nm39 = c91204No.A03;
                        c91194Nm39.A0Y = typedArrayObtainStyledAttributes.getInt(index2, c91194Nm39.A0Y);
                        continue;
                    case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                        C91194Nm c91194Nm40 = c91204No.A03;
                        c91194Nm40.A0s = typedArrayObtainStyledAttributes.getInt(index2, c91194Nm40.A0s);
                        continue;
                    case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                        C91174Nk c91174Nk3 = c91204No.A05;
                        c91174Nk3.A00 = typedArrayObtainStyledAttributes.getFloat(index2, c91174Nk3.A00);
                        continue;
                    case 44:
                        C91184Nl c91184Nl2 = c91204No.A06;
                        c91184Nl2.A0C = true;
                        c91184Nl2.A00 = typedArrayObtainStyledAttributes.getDimension(index2, c91184Nl2.A00);
                        continue;
                    case 45:
                        C91184Nl c91184Nl3 = c91204No.A06;
                        c91184Nl3.A02 = typedArrayObtainStyledAttributes.getFloat(index2, c91184Nl3.A02);
                        continue;
                    case 46:
                        C91184Nl c91184Nl4 = c91204No.A06;
                        c91184Nl4.A03 = typedArrayObtainStyledAttributes.getFloat(index2, c91184Nl4.A03);
                        continue;
                    case 47:
                        C91184Nl c91184Nl5 = c91204No.A06;
                        c91184Nl5.A04 = typedArrayObtainStyledAttributes.getFloat(index2, c91184Nl5.A04);
                        continue;
                    case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                        C91184Nl c91184Nl6 = c91204No.A06;
                        c91184Nl6.A05 = typedArrayObtainStyledAttributes.getFloat(index2, c91184Nl6.A05);
                        continue;
                    case 49:
                        C91184Nl c91184Nl7 = c91204No.A06;
                        c91184Nl7.A06 = typedArrayObtainStyledAttributes.getDimension(index2, c91184Nl7.A06);
                        continue;
                    case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                        C91184Nl c91184Nl8 = c91204No.A06;
                        c91184Nl8.A07 = typedArrayObtainStyledAttributes.getDimension(index2, c91184Nl8.A07);
                        continue;
                    case 51:
                        C91184Nl c91184Nl9 = c91204No.A06;
                        c91184Nl9.A08 = typedArrayObtainStyledAttributes.getDimension(index2, c91184Nl9.A08);
                        continue;
                    case 52:
                        C91184Nl c91184Nl10 = c91204No.A06;
                        c91184Nl10.A09 = typedArrayObtainStyledAttributes.getDimension(index2, c91184Nl10.A09);
                        continue;
                    case 53:
                        C91184Nl c91184Nl11 = c91204No.A06;
                        c91184Nl11.A0A = typedArrayObtainStyledAttributes.getDimension(index2, c91184Nl11.A0A);
                        continue;
                    case 54:
                        C91194Nm c91194Nm41 = c91204No.A03;
                        c91194Nm41.A0t = typedArrayObtainStyledAttributes.getInt(index2, c91194Nm41.A0t);
                        continue;
                    case 55:
                        C91194Nm c91194Nm42 = c91204No.A03;
                        c91194Nm42.A0V = typedArrayObtainStyledAttributes.getInt(index2, c91194Nm42.A0V);
                        continue;
                    case C0251MC.android_payment.__CONFIG__ /* 56 */:
                        C91194Nm c91194Nm43 = c91204No.A03;
                        c91194Nm43.A0u = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c91194Nm43.A0u);
                        continue;
                    case 57:
                        C91194Nm c91194Nm44 = c91204No.A03;
                        c91194Nm44.A0W = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c91194Nm44.A0W);
                        continue;
                    case 58:
                        C91194Nm c91194Nm45 = c91204No.A03;
                        c91194Nm45.A0v = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c91194Nm45.A0v);
                        continue;
                    case 59:
                        C91194Nm c91194Nm46 = c91204No.A03;
                        c91194Nm46.A0X = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c91194Nm46.A0X);
                        continue;
                    case 60:
                        C91184Nl c91184Nl12 = c91204No.A06;
                        c91184Nl12.A01 = typedArrayObtainStyledAttributes.getFloat(index2, c91184Nl12.A01);
                        continue;
                    case 61:
                        C91194Nm c91194Nm47 = c91204No.A03;
                        c91194Nm47.A0F = A00(typedArrayObtainStyledAttributes, index2, c91194Nm47.A0F);
                        continue;
                    case 62:
                        C91194Nm c91194Nm48 = c91204No.A03;
                        c91194Nm48.A0G = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c91194Nm48.A0G);
                        continue;
                    case StringTreeSet.PAYLOAD_MASK /* 63 */:
                        C91194Nm c91194Nm49 = c91204No.A03;
                        c91194Nm49.A00 = typedArrayObtainStyledAttributes.getFloat(index2, c91194Nm49.A00);
                        continue;
                    case 64:
                        C4Nn c4Nn3 = c91204No.A04;
                        c4Nn3.A04 = A00(typedArrayObtainStyledAttributes, index2, c4Nn3.A04);
                        continue;
                    case 65:
                        int i4 = typedArrayObtainStyledAttributes.peekValue(index2).type;
                        c91204No.A04.A0B = i4 == 3 ? typedArrayObtainStyledAttributes.getString(index2) : AbstractC92264Ta.A00[typedArrayObtainStyledAttributes.getInteger(index2, 0)];
                        continue;
                    case 66:
                        c91204No.A04.A05 = typedArrayObtainStyledAttributes.getInt(index2, 0);
                        continue;
                    case 67:
                        C4Nn c4Nn4 = c91204No.A04;
                        c4Nn4.A01 = typedArrayObtainStyledAttributes.getFloat(index2, c4Nn4.A01);
                        continue;
                    case 68:
                        C91174Nk c91174Nk4 = c91204No.A05;
                        c91174Nk4.A01 = typedArrayObtainStyledAttributes.getFloat(index2, c91174Nk4.A01);
                        continue;
                    case 69:
                        c91204No.A03.A07 = typedArrayObtainStyledAttributes.getFloat(index2, 1.0f);
                        continue;
                    case 70:
                        c91204No.A03.A02 = typedArrayObtainStyledAttributes.getFloat(index2, 1.0f);
                        continue;
                    case 71:
                        Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                        continue;
                    case 72:
                        C91194Nm c91194Nm50 = c91204No.A03;
                        c91194Nm50.A0c = typedArrayObtainStyledAttributes.getInt(index2, c91194Nm50.A0c);
                        continue;
                    case 73:
                        C91194Nm c91194Nm51 = c91204No.A03;
                        c91194Nm51.A0d = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c91194Nm51.A0d);
                        continue;
                    case 74:
                        c91204No.A03.A0y = typedArrayObtainStyledAttributes.getString(index2);
                        continue;
                    case 75:
                        C91194Nm c91194Nm52 = c91204No.A03;
                        c91194Nm52.A13 = typedArrayObtainStyledAttributes.getBoolean(index2, c91194Nm52.A13);
                        continue;
                    case 76:
                        C4Nn c4Nn5 = c91204No.A04;
                        c4Nn5.A06 = typedArrayObtainStyledAttributes.getInt(index2, c4Nn5.A06);
                        continue;
                    case 77:
                        c91204No.A03.A0x = typedArrayObtainStyledAttributes.getString(index2);
                        continue;
                    case 78:
                        C91174Nk c91174Nk5 = c91204No.A05;
                        c91174Nk5.A02 = typedArrayObtainStyledAttributes.getInt(index2, c91174Nk5.A02);
                        continue;
                    case 79:
                        C4Nn c4Nn6 = c91204No.A04;
                        c4Nn6.A00 = typedArrayObtainStyledAttributes.getFloat(index2, c4Nn6.A00);
                        continue;
                    case 80:
                        C91194Nm c91194Nm53 = c91204No.A03;
                        c91194Nm53.A10 = typedArrayObtainStyledAttributes.getBoolean(index2, c91194Nm53.A10);
                        continue;
                    case 81:
                        C91194Nm c91194Nm54 = c91204No.A03;
                        c91194Nm54.A0z = typedArrayObtainStyledAttributes.getBoolean(index2, c91194Nm54.A0z);
                        continue;
                    case 82:
                        C4Nn c4Nn7 = c91204No.A04;
                        c4Nn7.A03 = typedArrayObtainStyledAttributes.getInteger(index2, c4Nn7.A03);
                        continue;
                    case 83:
                        C91184Nl c91184Nl13 = c91204No.A06;
                        c91184Nl13.A0B = A00(typedArrayObtainStyledAttributes, index2, c91184Nl13.A0B);
                        continue;
                    case 84:
                        C4Nn c4Nn8 = c91204No.A04;
                        c4Nn8.A09 = typedArrayObtainStyledAttributes.getInteger(index2, c4Nn8.A09);
                        continue;
                    case 85:
                        C4Nn c4Nn9 = c91204No.A04;
                        c4Nn9.A02 = typedArrayObtainStyledAttributes.getFloat(index2, c4Nn9.A02);
                        continue;
                    case 86:
                        TypedValue typedValuePeekValue2 = typedArrayObtainStyledAttributes.peekValue(index2);
                        if (typedValuePeekValue2.type == 1) {
                            c4Nn = c91204No.A04;
                        } else {
                            int i5 = typedValuePeekValue2.type;
                            c4Nn = c91204No.A04;
                            if (i5 == 3) {
                                String string2 = typedArrayObtainStyledAttributes.getString(index2);
                                c4Nn.A0A = string2;
                                if (string2.indexOf("/") > 0) {
                                }
                            } else {
                                typedArrayObtainStyledAttributes.getInteger(index2, c4Nn.A08);
                            }
                        }
                        c4Nn.A08 = typedArrayObtainStyledAttributes.getResourceId(index2, -1);
                        continue;
                    case 87:
                        sbA0k = AnonymousClass001.A0k();
                        str = "unused attribute 0x";
                        break;
                    case 88:
                    case 89:
                    case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                    default:
                        sbA0k = AnonymousClass001.A0k();
                        str = "Unknown attribute 0x";
                        break;
                    case 91:
                        C91194Nm c91194Nm55 = c91204No.A03;
                        c91194Nm55.A0B = A00(typedArrayObtainStyledAttributes, index2, c91194Nm55.A0B);
                        continue;
                    case 92:
                        C91194Nm c91194Nm56 = c91204No.A03;
                        c91194Nm56.A0A = A00(typedArrayObtainStyledAttributes, index2, c91194Nm56.A0A);
                        continue;
                    case 93:
                        C91194Nm c91194Nm57 = c91204No.A03;
                        c91194Nm57.A08 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c91194Nm57.A08);
                        continue;
                    case 94:
                        C91194Nm c91194Nm58 = c91204No.A03;
                        c91194Nm58.A0M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c91194Nm58.A0M);
                        continue;
                    case 95:
                        A05(typedArrayObtainStyledAttributes, c91204No.A03, index2, 0);
                        continue;
                    case 96:
                        A05(typedArrayObtainStyledAttributes, c91204No.A03, index2, 1);
                        continue;
                    case 97:
                        C91194Nm c91194Nm59 = c91204No.A03;
                        c91194Nm59.A0h = typedArrayObtainStyledAttributes.getInt(index2, c91194Nm59.A0h);
                        continue;
                }
                sbA0k.append(str);
                C18N.A1Q(sbA0k, index2);
                sbA0k.append("   ");
                sbA0k.append(sparseIntArray.get(index2));
                Log.w("ConstraintSet", sbA0k.toString());
            }
            C91194Nm c91194Nm60 = c91204No.A03;
            if (c91194Nm60.A0y != null) {
                c91194Nm60.A15 = null;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        return c91204No;
    }

    public static C91204No A04(C4Np c4Np, int i) {
        HashMap map = c4Np.A00;
        Integer numValueOf = Integer.valueOf(i);
        if (!map.containsKey(numValueOf)) {
            map.put(numValueOf, new C91204No());
        }
        return (C91204No) map.get(numValueOf);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A05(TypedArray typedArray, Object obj, int i, int i2) {
        int i3;
        int i4;
        int dimensionPixelSize;
        boolean z;
        int i5;
        int i6 = typedArray.peekValue(i).type;
        if (i6 == 3) {
            String string = typedArray.getString(i);
            if (string != null) {
                int iIndexOf = string.indexOf(61);
                int length = string.length();
                if (iIndexOf <= 0 || iIndexOf >= length - 1) {
                    return;
                }
                String strSubstring = string.substring(0, iIndexOf);
                String strSubstring2 = string.substring(iIndexOf + 1);
                if (strSubstring2.length() > 0) {
                    String strTrim = strSubstring.trim();
                    String strTrim2 = strSubstring2.trim();
                    if ("ratio".equalsIgnoreCase(strTrim)) {
                        if (obj instanceof C125605vf) {
                            C125605vf c125605vf = (C125605vf) obj;
                            if (i2 == 0) {
                                ((ViewGroup.LayoutParams) c125605vf).width = 0;
                            } else {
                                ((ViewGroup.LayoutParams) c125605vf).height = 0;
                            }
                            A06(c125605vf, strTrim2);
                            return;
                        }
                        if (obj instanceof C91194Nm) {
                            ((C91194Nm) obj).A0w = strTrim2;
                            return;
                        } else {
                            if (obj instanceof C92464Ug) {
                                ((C92464Ug) obj).A02(5, strTrim2);
                                return;
                            }
                            return;
                        }
                    }
                    try {
                        if ("weight".equalsIgnoreCase(strTrim)) {
                            float f = Float.parseFloat(strTrim2);
                            if (obj instanceof C125605vf) {
                                C125605vf c125605vf2 = (C125605vf) obj;
                                if (i2 == 0) {
                                    ((ViewGroup.LayoutParams) c125605vf2).width = 0;
                                    c125605vf2.A03 = f;
                                    return;
                                } else {
                                    ((ViewGroup.LayoutParams) c125605vf2).height = 0;
                                    c125605vf2.A0A = f;
                                    return;
                                }
                            }
                            if (obj instanceof C91194Nm) {
                                C91194Nm c91194Nm = (C91194Nm) obj;
                                if (i2 == 0) {
                                    c91194Nm.A0g = 0;
                                    c91194Nm.A04 = f;
                                    return;
                                } else {
                                    c91194Nm.A0e = 0;
                                    c91194Nm.A06 = f;
                                    return;
                                }
                            }
                            if (obj instanceof C92464Ug) {
                                C92464Ug c92464Ug = (C92464Ug) obj;
                                if (i2 == 0) {
                                    c92464Ug.A01(23, 0);
                                    i4 = 39;
                                } else {
                                    c92464Ug.A01(21, 0);
                                    i4 = 40;
                                }
                                c92464Ug.A00(i4, f);
                                return;
                            }
                            return;
                        }
                        if ("parent".equalsIgnoreCase(strTrim)) {
                            float fMax = Math.max(0.0f, Math.min(1.0f, Float.parseFloat(strTrim2)));
                            if (obj instanceof C125605vf) {
                                C125605vf c125605vf3 = (C125605vf) obj;
                                if (i2 == 0) {
                                    ((ViewGroup.LayoutParams) c125605vf3).width = 0;
                                    c125605vf3.A08 = fMax;
                                    c125605vf3.A0j = 2;
                                    return;
                                } else {
                                    ((ViewGroup.LayoutParams) c125605vf3).height = 0;
                                    c125605vf3.A07 = fMax;
                                    c125605vf3.A0i = 2;
                                    return;
                                }
                            }
                            if (obj instanceof C91194Nm) {
                                C91194Nm c91194Nm2 = (C91194Nm) obj;
                                if (i2 == 0) {
                                    c91194Nm2.A0g = 0;
                                    c91194Nm2.A07 = fMax;
                                    c91194Nm2.A0t = 2;
                                    return;
                                } else {
                                    c91194Nm2.A0e = 0;
                                    c91194Nm2.A02 = fMax;
                                    c91194Nm2.A0V = 2;
                                    return;
                                }
                            }
                            if (obj instanceof C92464Ug) {
                                C92464Ug c92464Ug2 = (C92464Ug) obj;
                                if (i2 == 0) {
                                    c92464Ug2.A01(23, 0);
                                    i3 = 54;
                                } else {
                                    c92464Ug2.A01(21, 0);
                                    i3 = 55;
                                }
                                c92464Ug2.A01(i3, 2);
                                return;
                            }
                            return;
                        }
                        return;
                    } catch (NumberFormatException unused) {
                        return;
                    }
                }
                return;
            }
            return;
        }
        int i7 = 0;
        if (i6 != 5) {
            dimensionPixelSize = typedArray.getInt(i, 0);
            if (dimensionPixelSize != -4) {
                if (dimensionPixelSize != -3 && (dimensionPixelSize == -2 || dimensionPixelSize == -1)) {
                }
                z = false;
                if (obj instanceof C125605vf) {
                    C125605vf c125605vf4 = (C125605vf) obj;
                    if (i2 == 0) {
                        ((ViewGroup.LayoutParams) c125605vf4).width = i7;
                        c125605vf4.A11 = z;
                        return;
                    } else {
                        ((ViewGroup.LayoutParams) c125605vf4).height = i7;
                        c125605vf4.A10 = z;
                        return;
                    }
                }
                if (obj instanceof C91194Nm) {
                    C91194Nm c91194Nm3 = (C91194Nm) obj;
                    if (i2 == 0) {
                        c91194Nm3.A0g = i7;
                        c91194Nm3.A10 = z;
                        return;
                    } else {
                        c91194Nm3.A0e = i7;
                        c91194Nm3.A0z = z;
                        return;
                    }
                }
                if (obj instanceof C92464Ug) {
                    C92464Ug c92464Ug3 = (C92464Ug) obj;
                    if (i2 == 0) {
                        c92464Ug3.A01(23, i7);
                        i5 = 80;
                    } else {
                        c92464Ug3.A01(21, i7);
                        i5 = 81;
                    }
                    c92464Ug3.A03(i5, z);
                    return;
                }
                return;
            }
            z = true;
            i7 = -2;
            if (obj instanceof C125605vf) {
            }
        } else {
            dimensionPixelSize = typedArray.getDimensionPixelSize(i, 0);
        }
        i7 = dimensionPixelSize;
        z = false;
        if (obj instanceof C125605vf) {
        }
    }

    public static void A06(C125605vf c125605vf, String str) {
        float fAbs = Float.NaN;
        int i = -1;
        if (str != null) {
            int length = str.length();
            int iIndexOf = str.indexOf(44);
            int i2 = 0;
            if (iIndexOf > 0 && iIndexOf < length - 1) {
                String strSubstring = str.substring(0, iIndexOf);
                if (strSubstring.equalsIgnoreCase("W")) {
                    i = 0;
                } else if (strSubstring.equalsIgnoreCase("H")) {
                    i = 1;
                }
                i2 = iIndexOf + 1;
            }
            int iIndexOf2 = str.indexOf(58);
            try {
                if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                    String strSubstring2 = str.substring(i2);
                    if (strSubstring2.length() > 0) {
                        fAbs = Float.parseFloat(strSubstring2);
                    }
                } else {
                    String strSubstring3 = str.substring(i2, iIndexOf2);
                    String strSubstring4 = str.substring(iIndexOf2 + 1);
                    if (strSubstring3.length() > 0 && strSubstring4.length() > 0) {
                        float f = Float.parseFloat(strSubstring3);
                        float f2 = Float.parseFloat(strSubstring4);
                        if (f > 0.0f && f2 > 0.0f) {
                            fAbs = i == 1 ? Math.abs(f2 / f) : Math.abs(f / f2);
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
        c125605vf.A0z = str;
        c125605vf.A04 = fAbs;
        c125605vf.A0Z = i;
    }

    public static int[] A07(View view, String str) throws IllegalAccessException, IllegalArgumentException {
        int iA01;
        HashMap map;
        String[] strArrSplit = str.split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
        Context context = view.getContext();
        int length = strArrSplit.length;
        int[] iArr = new int[length];
        int i = 0;
        int i2 = 0;
        while (i < length) {
            String strTrim = strArrSplit[i].trim();
            try {
                iA01 = C7TW.class.getField(strTrim).getInt(null);
            } catch (Exception unused) {
                iA01 = 0;
            }
            if (iA01 == 0) {
                iA01 = RedexResourcesCompat.getIdentifier(context.getResources(), strTrim, "id", context.getPackageName());
            }
            if (iA01 == 0 && view.isInEditMode() && (view.getParent() instanceof ConstraintLayout)) {
                ConstraintLayout constraintLayout = (ConstraintLayout) view.getParent();
                Object obj = (strTrim == null || (map = constraintLayout.A0D) == null || !map.containsKey(strTrim)) ? null : constraintLayout.A0D.get(strTrim);
                if (obj != null && (obj instanceof Integer)) {
                    iA01 = AnonymousClass001.A01(obj);
                }
            }
            iArr[i2] = iA01;
            i++;
            i2++;
        }
        return i2 != length ? Arrays.copyOf(iArr, i2) : iArr;
    }

    public void A08(ConstraintLayout constraintLayout) {
        A09(constraintLayout);
        constraintLayout.A0B = null;
        constraintLayout.requestLayout();
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x027e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0091 A[LOOP:1: B:24:0x008e->B:26:0x0091, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02ce A[LOOP:4: B:91:0x02cb->B:93:0x02ce, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A09(ConstraintLayout constraintLayout) {
        float top;
        StringBuilder sbA0k;
        Method method;
        Object[] objArr;
        String resourceEntryName;
        int childCount = constraintLayout.getChildCount();
        HashMap map = this.A00;
        HashSet hashSet = new HashSet(map.keySet());
        for (int i = 0; i < childCount; i++) {
            View childAt = constraintLayout.getChildAt(i);
            int id = childAt.getId();
            if (!map.containsKey(Integer.valueOf(id))) {
                try {
                    resourceEntryName = childAt.getContext().getResources().getResourceEntryName(childAt.getId());
                } catch (Exception unused) {
                    resourceEntryName = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                }
                Log.w("ConstraintSet", AbstractC10760Rg.A0Z("id unknown ", resourceEntryName));
            } else {
                if (id == -1) {
                    throw AnonymousClass001.A0T("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (id != -1 && map.containsKey(Integer.valueOf(id))) {
                    Integer numValueOf = Integer.valueOf(id);
                    hashSet.remove(numValueOf);
                    C91204No c91204No = (C91204No) map.get(numValueOf);
                    if (c91204No != null) {
                        if (childAt instanceof Barrier) {
                            C91194Nm c91194Nm = c91204No.A03;
                            c91194Nm.A0f = 1;
                            Barrier barrier = (Barrier) childAt;
                            barrier.setId(id);
                            barrier.A00 = c91194Nm.A0c;
                            int i2 = c91194Nm.A0d;
                            C125635vj c125635vj = barrier.A01;
                            c125635vj.A01 = i2;
                            c125635vj.A02 = c91194Nm.A13;
                            int[] iArrA07 = c91194Nm.A15;
                            if (iArrA07 != null) {
                                barrier.A03 = null;
                                ((AbstractC125615vh) barrier).A00 = 0;
                                for (int i3 : iArrA07) {
                                    AbstractC125615vh.A01(barrier, i3);
                                }
                            } else {
                                String str = c91194Nm.A0y;
                                if (str != null) {
                                    iArrA07 = A07(barrier, str);
                                    c91194Nm.A15 = iArrA07;
                                    barrier.A03 = null;
                                    ((AbstractC125615vh) barrier).A00 = 0;
                                    while (i < iArrA07.length) {
                                    }
                                }
                            }
                        }
                        C125605vf c125605vf = (C125605vf) childAt.getLayoutParams();
                        c125605vf.A00();
                        c91204No.A00(c125605vf);
                        HashMap map2 = c91204No.A02;
                        Class<?> cls = childAt.getClass();
                        Iterator it = map2.keySet().iterator();
                        while (it.hasNext()) {
                            String strA0h = AnonymousClass001.A0h(it);
                            C4UM c4um = (C4UM) map2.get(strA0h);
                            String strA0Z = !c4um.A07 ? AbstractC10760Rg.A0Z("set", strA0h) : strA0h;
                            try {
                                switch (c4um.A03.intValue()) {
                                    case 0:
                                        method = cls.getMethod(strA0Z, Integer.TYPE);
                                        objArr = new Object[]{Integer.valueOf(c4um.A02)};
                                        method.invoke(childAt, objArr);
                                        break;
                                    case 1:
                                        method = cls.getMethod(strA0Z, Float.TYPE);
                                        objArr = new Object[]{Float.valueOf(c4um.A00)};
                                        method.invoke(childAt, objArr);
                                        break;
                                    case 2:
                                        method = cls.getMethod(strA0Z, Integer.TYPE);
                                        objArr = new Object[]{Integer.valueOf(c4um.A01)};
                                        method.invoke(childAt, objArr);
                                        break;
                                    case 3:
                                        method = cls.getMethod(strA0Z, Drawable.class);
                                        ColorDrawable colorDrawable = new ColorDrawable();
                                        colorDrawable.setColor(c4um.A01);
                                        objArr = new Object[]{colorDrawable};
                                        method.invoke(childAt, objArr);
                                        break;
                                    case 4:
                                        method = cls.getMethod(strA0Z, CharSequence.class);
                                        objArr = new Object[]{c4um.A05};
                                        method.invoke(childAt, objArr);
                                        break;
                                    case 5:
                                        method = cls.getMethod(strA0Z, Boolean.TYPE);
                                        objArr = new Object[]{Boolean.valueOf(c4um.A06)};
                                        method.invoke(childAt, objArr);
                                        break;
                                    case 6:
                                        method = cls.getMethod(strA0Z, Float.TYPE);
                                        objArr = new Object[]{Float.valueOf(c4um.A00)};
                                        method.invoke(childAt, objArr);
                                        break;
                                    case 7:
                                        method = cls.getMethod(strA0Z, Integer.TYPE);
                                        objArr = new Object[]{Integer.valueOf(c4um.A02)};
                                        method.invoke(childAt, objArr);
                                        break;
                                }
                            } catch (IllegalAccessException | InvocationTargetException e) {
                                e = e;
                                sbA0k = AnonymousClass001.A0k();
                                AnonymousClass001.A1F(" Custom Attribute \"", strA0h, "\" not found on ", sbA0k);
                                sbA0k.append(cls.getName());
                                Log.e("TransitionLayout", sbA0k.toString(), e);
                            } catch (NoSuchMethodException e2) {
                                e = e2;
                                sbA0k = AnonymousClass001.A0k();
                                sbA0k.append(cls.getName());
                                sbA0k.append(" must have a method ");
                                sbA0k.append(strA0Z);
                                Log.e("TransitionLayout", sbA0k.toString(), e);
                            }
                        }
                        childAt.setLayoutParams(c125605vf);
                        C91174Nk c91174Nk = c91204No.A05;
                        if (c91174Nk.A02 == 0) {
                            childAt.setVisibility(c91174Nk.A03);
                        }
                        childAt.setAlpha(c91174Nk.A00);
                        C91184Nl c91184Nl = c91204No.A06;
                        childAt.setRotation(c91184Nl.A01);
                        childAt.setRotationX(c91184Nl.A02);
                        childAt.setRotationY(c91184Nl.A03);
                        childAt.setScaleX(c91184Nl.A04);
                        childAt.setScaleY(c91184Nl.A05);
                        if (c91184Nl.A0B != -1) {
                            if (((View) childAt.getParent()).findViewById(c91184Nl.A0B) != null) {
                                float top2 = (r11.getTop() + r11.getBottom()) / 2.0f;
                                float left = (r11.getLeft() + r11.getRight()) / 2.0f;
                                if (childAt.getRight() - childAt.getLeft() > 0 && childAt.getBottom() - childAt.getTop() > 0) {
                                    top = top2 - childAt.getTop();
                                    childAt.setPivotX(left - childAt.getLeft());
                                    childAt.setPivotY(top);
                                }
                            }
                            childAt.setTranslationX(c91184Nl.A08);
                            childAt.setTranslationY(c91184Nl.A09);
                            childAt.setTranslationZ(c91184Nl.A0A);
                            if (!c91184Nl.A0C) {
                                childAt.setElevation(c91184Nl.A00);
                            }
                        } else {
                            float f = c91184Nl.A06;
                            if (!Float.isNaN(f)) {
                                childAt.setPivotX(f);
                            }
                            top = c91184Nl.A07;
                            if (!Float.isNaN(top)) {
                                childAt.setPivotY(top);
                            }
                            childAt.setTranslationX(c91184Nl.A08);
                            childAt.setTranslationY(c91184Nl.A09);
                            childAt.setTranslationZ(c91184Nl.A0A);
                            if (!c91184Nl.A0C) {
                            }
                        }
                    }
                }
            }
        }
        Iterator it2 = hashSet.iterator();
        while (it2.hasNext()) {
            Number number = (Number) it2.next();
            C91204No c91204No2 = (C91204No) map.get(number);
            if (c91204No2 != null) {
                C91194Nm c91194Nm2 = c91204No2.A03;
                if (c91194Nm2.A0f == 1) {
                    Barrier barrier2 = new Barrier(constraintLayout.getContext());
                    barrier2.setId(number.intValue());
                    int[] iArrA072 = c91194Nm2.A15;
                    if (iArrA072 != null) {
                        barrier2.A03 = null;
                        ((AbstractC125615vh) barrier2).A00 = 0;
                        for (int i4 : iArrA072) {
                            AbstractC125615vh.A01(barrier2, i4);
                        }
                        barrier2.A00 = c91194Nm2.A0c;
                        barrier2.A01.A01 = c91194Nm2.A0d;
                        C125605vf c125605vf2 = new C125605vf(-2, -2);
                        barrier2.A07();
                        c91204No2.A00(c125605vf2);
                        constraintLayout.addView(barrier2, c125605vf2);
                    } else {
                        String str2 = c91194Nm2.A0y;
                        if (str2 != null) {
                            iArrA072 = A07(barrier2, str2);
                            c91194Nm2.A15 = iArrA072;
                            barrier2.A03 = null;
                            ((AbstractC125615vh) barrier2).A00 = 0;
                            while (i < iArrA072.length) {
                            }
                        }
                        barrier2.A00 = c91194Nm2.A0c;
                        barrier2.A01.A01 = c91194Nm2.A0d;
                        C125605vf c125605vf22 = new C125605vf(-2, -2);
                        barrier2.A07();
                        c91204No2.A00(c125605vf22);
                        constraintLayout.addView(barrier2, c125605vf22);
                    }
                }
                if (c91194Nm2.A14) {
                    View guideline = new Guideline(constraintLayout.getContext());
                    guideline.setId(number.intValue());
                    C125605vf c125605vf3 = new C125605vf(-2, -2);
                    c91204No2.A00(c125605vf3);
                    constraintLayout.addView(guideline, c125605vf3);
                }
            }
        }
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt2 = constraintLayout.getChildAt(i5);
            if (childAt2 instanceof AbstractC125615vh) {
                ((AbstractC125615vh) childAt2).A0B(constraintLayout);
            }
        }
    }

    public void A0A(ConstraintLayout constraintLayout) {
        StringBuilder sbA0k;
        Object objInvoke;
        C4UM c4um;
        int childCount = constraintLayout.getChildCount();
        HashMap map = this.A00;
        map.clear();
        for (int i = 0; i < childCount; i++) {
            View childAt = constraintLayout.getChildAt(i);
            C125605vf c125605vf = (C125605vf) childAt.getLayoutParams();
            int id = childAt.getId();
            if (id == -1) {
                throw AnonymousClass001.A0T("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!map.containsKey(Integer.valueOf(id))) {
                map.put(Integer.valueOf(id), new C91204No());
            }
            C91204No c91204No = (C91204No) map.get(Integer.valueOf(id));
            if (c91204No != null) {
                HashMap map2 = this.A01;
                HashMap map3 = new HashMap();
                Class<?> cls = childAt.getClass();
                Iterator it = map2.keySet().iterator();
                while (it.hasNext()) {
                    String strA0h = AnonymousClass001.A0h(it);
                    C4UM c4um2 = (C4UM) map2.get(strA0h);
                    try {
                        if (strA0h.equals("BackgroundColor")) {
                            objInvoke = Integer.valueOf(((ColorDrawable) childAt.getBackground()).getColor());
                            c4um = new C4UM();
                            c4um.A07 = false;
                            c4um.A04 = c4um2.A04;
                            c4um.A03 = c4um2.A03;
                        } else {
                            objInvoke = cls.getMethod(AbstractC10760Rg.A0Z("getMap", strA0h), null).invoke(childAt, null);
                            c4um = new C4UM();
                            c4um.A07 = false;
                            c4um.A04 = c4um2.A04;
                            c4um.A03 = c4um2.A03;
                        }
                        C4UM.A00(c4um, objInvoke);
                        map3.put(strA0h, c4um);
                    } catch (IllegalAccessException | InvocationTargetException e) {
                        e = e;
                        sbA0k = AnonymousClass001.A0k();
                        AnonymousClass001.A1F(" Custom Attribute \"", strA0h, "\" not found on ", sbA0k);
                        strA0h = cls.getName();
                        Log.e("TransitionLayout", AnonymousClass001.A0e(strA0h, sbA0k), e);
                    } catch (NoSuchMethodException e2) {
                        e = e2;
                        sbA0k = AnonymousClass001.A0k();
                        sbA0k.append(cls.getName());
                        sbA0k.append(" must have a method ");
                        Log.e("TransitionLayout", AnonymousClass001.A0e(strA0h, sbA0k), e);
                    }
                }
                c91204No.A02 = map3;
                c91204No.A00 = id;
                C91194Nm c91194Nm = c91204No.A03;
                c91194Nm.A0a = c125605vf.A0X;
                c91194Nm.A0b = c125605vf.A0Y;
                c91194Nm.A0k = c125605vf.A0p;
                c91194Nm.A0l = c125605vf.A0q;
                c91194Nm.A0r = c125605vf.A0u;
                c91194Nm.A0q = c125605vf.A0t;
                c91194Nm.A0E = c125605vf.A0G;
                c91194Nm.A0D = c125605vf.A0F;
                c91194Nm.A09 = c125605vf.A0C;
                c91194Nm.A0B = c125605vf.A0E;
                c91194Nm.A0A = c125605vf.A0D;
                c91194Nm.A0n = c125605vf.A0r;
                c91194Nm.A0o = c125605vf.A0s;
                c91194Nm.A0L = c125605vf.A0M;
                c91194Nm.A0K = c125605vf.A0L;
                c91194Nm.A03 = c125605vf.A02;
                c91194Nm.A05 = c125605vf.A09;
                c91194Nm.A0w = c125605vf.A0z;
                c91194Nm.A0F = c125605vf.A0H;
                c91194Nm.A0G = c125605vf.A0I;
                c91194Nm.A00 = c125605vf.A00;
                c91194Nm.A0H = c125605vf.A0J;
                c91194Nm.A0I = c125605vf.A0K;
                c91194Nm.A0i = c125605vf.A0o;
                c91194Nm.A01 = c125605vf.A01;
                c91194Nm.A0T = c125605vf.A0U;
                c91194Nm.A0U = c125605vf.A0V;
                c91194Nm.A0g = ((ViewGroup.LayoutParams) c125605vf).width;
                c91194Nm.A0e = ((ViewGroup.LayoutParams) c125605vf).height;
                c91194Nm.A0Z = ((ViewGroup.MarginLayoutParams) c125605vf).leftMargin;
                c91194Nm.A0j = ((ViewGroup.MarginLayoutParams) c125605vf).rightMargin;
                c91194Nm.A0p = ((ViewGroup.MarginLayoutParams) c125605vf).topMargin;
                c91194Nm.A0C = ((ViewGroup.MarginLayoutParams) c125605vf).bottomMargin;
                c91194Nm.A08 = c125605vf.A0B;
                c91194Nm.A06 = c125605vf.A0A;
                c91194Nm.A04 = c125605vf.A03;
                c91194Nm.A0s = c125605vf.A0v;
                c91194Nm.A0Y = c125605vf.A0W;
                c91194Nm.A10 = c125605vf.A11;
                c91194Nm.A0z = c125605vf.A10;
                c91194Nm.A0t = c125605vf.A0j;
                c91194Nm.A0V = c125605vf.A0i;
                c91194Nm.A0u = c125605vf.A0l;
                c91194Nm.A0W = c125605vf.A0k;
                c91194Nm.A0v = c125605vf.A0n;
                c91194Nm.A0X = c125605vf.A0m;
                c91194Nm.A07 = c125605vf.A08;
                c91194Nm.A02 = c125605vf.A07;
                c91194Nm.A0x = c125605vf.A0y;
                c91194Nm.A0S = c125605vf.A0T;
                c91194Nm.A0N = c125605vf.A0O;
                c91194Nm.A0P = c125605vf.A0Q;
                c91194Nm.A0Q = c125605vf.A0R;
                c91194Nm.A0R = c125605vf.A0S;
                c91194Nm.A0O = c125605vf.A0P;
                c91194Nm.A0M = c125605vf.A0N;
                c91194Nm.A0h = c125605vf.A0w;
                c91194Nm.A0J = c125605vf.getMarginEnd();
                c91194Nm.A0m = c125605vf.getMarginStart();
                C91174Nk c91174Nk = c91204No.A05;
                c91174Nk.A03 = childAt.getVisibility();
                c91174Nk.A00 = childAt.getAlpha();
                C91184Nl c91184Nl = c91204No.A06;
                c91184Nl.A01 = childAt.getRotation();
                c91184Nl.A02 = childAt.getRotationX();
                c91184Nl.A03 = childAt.getRotationY();
                c91184Nl.A04 = childAt.getScaleX();
                c91184Nl.A05 = childAt.getScaleY();
                float pivotX = childAt.getPivotX();
                float pivotY = childAt.getPivotY();
                if (pivotX != 0.0d || pivotY != 0.0d) {
                    c91184Nl.A06 = pivotX;
                    c91184Nl.A07 = pivotY;
                }
                c91184Nl.A08 = childAt.getTranslationX();
                c91184Nl.A09 = childAt.getTranslationY();
                c91184Nl.A0A = childAt.getTranslationZ();
                if (c91184Nl.A0C) {
                    c91184Nl.A00 = childAt.getElevation();
                }
                if (childAt instanceof Barrier) {
                    Barrier barrier = (Barrier) childAt;
                    C91194Nm c91194Nm2 = c91204No.A03;
                    c91194Nm2.A13 = barrier.A01.A02;
                    c91194Nm2.A15 = Arrays.copyOf(barrier.A05, ((AbstractC125615vh) barrier).A00);
                    c91194Nm2.A0c = barrier.A00;
                    c91194Nm2.A0d = barrier.A01.A01;
                }
            }
        }
    }
}
